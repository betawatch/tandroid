// default package

import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qm1 implements re, ol7, xx5, by5, ac9, uff, y55, s02, p61, ResultCallback, q61, af9, dj5, aw2, ew1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;

    public /* synthetic */ qm1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override // uff
    public final void a(View view, RectF rectF) {
        yv1 yv1Var = this.b;
        yv1Var.m1.g0(rectF.top - yv1Var.q1.getBackgroundTranslationY(), rectF.left, 0.0f, yv1Var.q1.getBackgroundSizeY());
    }

    @Override // aw2
    public final void b() {
        yv1 yv1Var = this.b;
        if (yv1Var.R3 != null || yv1Var.getParentActivity() == null) {
            return;
        }
        yv1Var.o6();
        yv1Var.R3.m(yv1Var.q6, yv1Var.f, 8);
    }

    @Override // s02
    public final void c(boolean z, boolean z2) {
        yv1 yv1Var = this.b;
        yv1Var.f1.j(yv1Var.Oa.f(), z, z2);
    }

    @Override // ac9
    public final void d(ArrayList arrayList) {
        switch (this.a) {
            case 9:
                yv1 yv1Var = this.b;
                if (yv1Var.getParentActivity() != null && yv1Var.getParentActivity() != null) {
                    pr1 pr1Var = new pr1(yv1Var, yv1Var, yv1Var.getParentActivity(), yv1Var.Na, arrayList);
                    boolean g8 = yv1Var.g8();
                    pr1Var.j0 = g8;
                    pr1Var.h = g8;
                    pr1Var.q0 = false;
                    yv1Var.T5(false);
                    yv1Var.showDialog(pr1Var);
                    break;
                }
                break;
            default:
                yv1 yv1Var2 = this.b;
                if (yv1Var2.getParentActivity() != null && yv1Var2.getParentActivity() != null) {
                    zq1 zq1Var = new zq1(yv1Var2, yv1Var2, yv1Var2.getParentActivity(), yv1Var2.Na, arrayList, (byte) 0);
                    boolean g82 = yv1Var2.g8();
                    zq1Var.j0 = g82;
                    zq1Var.h = g82;
                    zq1Var.q0 = false;
                    yv1Var2.T5(false);
                    yv1Var2.showDialog(zq1Var);
                    break;
                }
                break;
        }
    }

    @Override // af9
    public final boolean f(int i, View view) {
        yv1 yv1Var = this.b;
        boolean z = false;
        if (yv1Var.getParentActivity() != null) {
            x77 adapter = yv1Var.b2.getAdapter();
            if ((adapter.M != null || adapter.N != null) && i != 0) {
                x77 adapter2 = yv1Var.b2.getAdapter();
                if (adapter2.A0 != null && !adapter2.l0) {
                    return false;
                }
                Object J = yv1Var.b2.getAdapter().J(i - 1);
                if (J instanceof u77) {
                    u77 u77Var = (u77) J;
                    if (yv1Var.b2.getAdapter().N != null && e3f.h) {
                        yv1Var.e0.setFieldText("");
                        rs1 rs1Var = yv1Var.e0;
                        String str = u77Var.a;
                        tub tubVar = yv1Var.e;
                        if (tubVar != null && tubVar.megagroup) {
                            z = true;
                        }
                        rs1Var.R1(null, str, true, z);
                        return true;
                    }
                } else if (J instanceof String) {
                    if (yv1Var.b2.getAdapter().N == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yv1Var.Na, yv1Var.getParentActivity());
                        String M0 = ki6.M0(R.string.AppName, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        zeVar.X = ki6.M0(2131751985, null);
                        alertDialog$Builder.j(ki6.M0(2131752022, null), new qm1(yv1Var, (byte) 25));
                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                        yv1Var.showDialog(zeVar);
                        return true;
                    }
                    if (e3f.h) {
                        yv1Var.e0.setFieldText("");
                        rs1 rs1Var2 = yv1Var.e0;
                        String str2 = (String) J;
                        tub tubVar2 = yv1Var.e;
                        if (tubVar2 != null && tubVar2.megagroup) {
                            z = true;
                        }
                        rs1Var2.R1(null, str2, true, z);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // dj5
    public final void g(int i, ArrayList arrayList) {
        yv1 yv1Var = this.b;
        yv1Var.getMessagesController().l(yv1Var.e, yv1Var, arrayList, i, null, null, null);
        yv1Var.getMessagesController().j2(yv1Var.q6, yv1Var.f, yv1Var.e);
        yv1Var.Sd(true);
        yv1Var.pd(true);
    }

    @Override // p61
    public final void h(int i) {
        yv1 yv1Var = this.b;
        byte b = 1;
        if (i == 1) {
            yv1Var.ua();
            return;
        }
        if (i == 2) {
            yv1Var.ha();
            return;
        }
        byte b2 = 0;
        if (i == 3) {
            yv1Var.W4 = true;
            yv1Var.getMessagesController().z1(yv1Var.q6, yv1Var.b(), yv1Var.E1, true, new co1(yv1Var, b2));
            return;
        }
        if (i == 4) {
            yv1Var.W4 = true;
            yv1Var.getMessagesController().z1(yv1Var.q6, yv1Var.b(), yv1Var.F1, false, new co1(yv1Var, b));
            return;
        }
        if (i == 6) {
            yv1Var.G7(true);
            return;
        }
        if (i == 5) {
            yv1Var.G7(false);
        } else if (i == 0) {
            w51 w51Var = yv1Var.c2;
            if (w51Var != null) {
                w51Var.U0(0, null);
            }
            yv1Var.xa();
        }
    }

    @Override // ol7
    public final void n(boolean z) {
        yv1 yv1Var = this.b;
        yv7 notificationCenter = yv1Var.getNotificationCenter();
        int i = yv7.s;
        notificationCenter.n(yv1Var, i);
        yv1Var.getNotificationCenter().k(i, new Object[0]);
        yv1Var.finishFragment();
        yv1Var.getNotificationCenter().k(yv7.L2, Long.valueOf(yv1Var.q6), yv1Var.f, yv1Var.e, Boolean.valueOf(z));
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        x24 x24Var = (x24) obj;
        yv1 yv1Var = this.b;
        wv1 wv1Var = yv1Var.Na;
        wv1Var.s(x24Var, wv1Var.g, yv1Var.m6 != 0, null, false);
    }

    @Override // y55
    public final void q(int i) {
        this.b.V7(i);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                bb7 bb7Var = yv1Var.C5;
                if (bb7Var != null) {
                    bb7Var.d(null, yv1Var.q6);
                }
                yv1Var.L6();
                break;
            case 1:
                yv1Var.Ca(1);
                break;
            case 2:
                yv1Var.getMessagesController().A5(null, yv1Var.f.id);
                break;
            case 4:
                yv1Var.finishFragment();
                break;
            case 5:
                ws1 ws1Var = yv1Var.I0;
                if (ws1Var != null) {
                    ws1Var.callOnClick();
                    break;
                }
                break;
            case 6:
                yv1Var.finishFragment();
                break;
            case 11:
                yv1Var.getLocationController().k(yv1Var.q6);
                break;
            case 13:
                yv1Var.getClass();
                yv1Var.showDialog(new yt1(yv1Var, yv1Var.getParentActivity(), yv1Var, (byte) 0));
                break;
            case 14:
                yv1Var.o6();
                UndoView undoView = yv1Var.R3;
                if (undoView != null) {
                    undoView.j(75, 0L, null);
                    break;
                }
                break;
            case 15:
                bb7 bb7Var2 = yv1Var.C5;
                if (bb7Var2 != null && bb7Var2.d != null) {
                    yv1Var.Ca(0);
                    break;
                }
                break;
            case 16:
                yv1Var.M7(true);
                break;
            case 24:
                xa7 xa7Var = (xa7) yv1Var.c5.get(Integer.valueOf(yv1Var.e5));
                if (xa7Var == null) {
                    xa7Var = (xa7) yv1Var.L6[0].get(yv1Var.e5);
                }
                yv1Var.Zc(xa7Var);
                break;
            default:
                x77 adapter = yv1Var.b2.getAdapter();
                adapter.x.c();
                adapter.M.clear();
                adapter.f();
                jf4 jf4Var = adapter.Z;
                if (jf4Var != null) {
                    jf4Var.O(false);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    @Override // dj5
    public final void e(qzc qzcVar) {
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
