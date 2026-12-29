// default package

import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm1 implements re, tm7, yx5, cy5, sd9, rjf, z55, t02, q61, r61, ResultCallback, fj5, bw2, sg9, ew1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;

    public /* synthetic */ rm1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override // rjf
    public final void a(View view, RectF rectF) {
        yv1 yv1Var = this.b;
        yv1Var.m1.g0(rectF.top - yv1Var.q1.getBackgroundTranslationY(), rectF.left, 0.0f, yv1Var.q1.getBackgroundSizeY());
    }

    @Override // bw2
    public final void b() {
        yv1 yv1Var = this.b;
        if (yv1Var.R3 != null || yv1Var.getParentActivity() == null) {
            return;
        }
        yv1Var.o6();
        yv1Var.R3.m(yv1Var.q6, yv1Var.f, 8);
    }

    @Override // t02
    public final void c(boolean z, boolean z2) {
        yv1 yv1Var = this.b;
        yv1Var.f1.j(yv1Var.Oa.f(), z, z2);
    }

    @Override // sd9
    public final void d(ArrayList arrayList) {
        switch (this.a) {
            case 9:
                yv1 yv1Var = this.b;
                if (yv1Var.getParentActivity() != null && yv1Var.getParentActivity() != null) {
                    rr1 rr1Var = new rr1(yv1Var, yv1Var, yv1Var.getParentActivity(), yv1Var.Na, arrayList);
                    boolean g8 = yv1Var.g8();
                    rr1Var.j0 = g8;
                    rr1Var.h = g8;
                    rr1Var.q0 = false;
                    yv1Var.T5(false);
                    yv1Var.showDialog(rr1Var);
                    break;
                }
                break;
            default:
                yv1 yv1Var2 = this.b;
                if (yv1Var2.getParentActivity() != null && yv1Var2.getParentActivity() != null) {
                    br1 br1Var = new br1(yv1Var2, yv1Var2, yv1Var2.getParentActivity(), yv1Var2.Na, arrayList, (byte) 0);
                    boolean g82 = yv1Var2.g8();
                    br1Var.j0 = g82;
                    br1Var.h = g82;
                    br1Var.q0 = false;
                    yv1Var2.T5(false);
                    yv1Var2.showDialog(br1Var);
                    break;
                }
                break;
        }
    }

    @Override // sg9
    public final boolean f(int i, View view) {
        yv1 yv1Var = this.b;
        boolean z = false;
        if (yv1Var.getParentActivity() != null) {
            d97 adapter = yv1Var.b2.getAdapter();
            if ((adapter.M != null || adapter.N != null) && i != 0) {
                d97 adapter2 = yv1Var.b2.getAdapter();
                if (adapter2.A0 != null && !adapter2.l0) {
                    return false;
                }
                Object J = yv1Var.b2.getAdapter().J(i - 1);
                if (J instanceof a97) {
                    a97 a97Var = (a97) J;
                    if (yv1Var.b2.getAdapter().N != null && w6f.h) {
                        yv1Var.e0.setFieldText("");
                        ts1 ts1Var = yv1Var.e0;
                        String str = a97Var.a;
                        bxb bxbVar = yv1Var.e;
                        if (bxbVar != null && bxbVar.megagroup) {
                            z = true;
                        }
                        ts1Var.R1(null, str, true, z);
                        return true;
                    }
                } else if (J instanceof String) {
                    if (yv1Var.b2.getAdapter().N == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yv1Var.Na, yv1Var.getParentActivity());
                        String M0 = fj6.M0(R.string.AppName, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        zeVar.X = fj6.M0(2131751985, null);
                        alertDialog$Builder.j(fj6.M0(2131752022, null), new rm1(yv1Var, (byte) 25));
                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                        yv1Var.showDialog(zeVar);
                        return true;
                    }
                    if (w6f.h) {
                        yv1Var.e0.setFieldText("");
                        ts1 ts1Var2 = yv1Var.e0;
                        String str2 = (String) J;
                        bxb bxbVar2 = yv1Var.e;
                        if (bxbVar2 != null && bxbVar2.megagroup) {
                            z = true;
                        }
                        ts1Var2.R1(null, str2, true, z);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // q61
    public final void g(int i) {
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
            yv1Var.getMessagesController().z1(yv1Var.q6, yv1Var.b(), yv1Var.E1, true, new do1(yv1Var, b2));
            return;
        }
        if (i == 4) {
            yv1Var.W4 = true;
            yv1Var.getMessagesController().z1(yv1Var.q6, yv1Var.b(), yv1Var.F1, false, new do1(yv1Var, b));
            return;
        }
        if (i == 6) {
            yv1Var.G7(true);
            return;
        }
        if (i == 5) {
            yv1Var.G7(false);
        } else if (i == 0) {
            x51 x51Var = yv1Var.c2;
            if (x51Var != null) {
                x51Var.U0(0, null);
            }
            yv1Var.xa();
        }
    }

    @Override // fj5
    public final void h(int i, ArrayList arrayList) {
        yv1 yv1Var = this.b;
        yv1Var.getMessagesController().l(yv1Var.e, yv1Var, arrayList, i, null, null, null);
        yv1Var.getMessagesController().j2(yv1Var.q6, yv1Var.f, yv1Var.e);
        yv1Var.Ud(true);
        yv1Var.rd(true);
    }

    @Override // z55
    public final void l(int i) {
        this.b.V7(i);
    }

    @Override // tm7
    public final void n(boolean z) {
        yv1 yv1Var = this.b;
        ex7 notificationCenter = yv1Var.getNotificationCenter();
        int i = ex7.s;
        notificationCenter.n(yv1Var, i);
        yv1Var.getNotificationCenter().k(i, new Object[0]);
        yv1Var.finishFragment();
        yv1Var.getNotificationCenter().k(ex7.L2, Long.valueOf(yv1Var.q6), yv1Var.f, yv1Var.e, Boolean.valueOf(z));
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        y24 y24Var = (y24) obj;
        yv1 yv1Var = this.b;
        wv1 wv1Var = yv1Var.Na;
        wv1Var.s(y24Var, wv1Var.g, yv1Var.m6 != 0, null, false);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                hc7 hc7Var = yv1Var.C5;
                if (hc7Var != null) {
                    hc7Var.d(null, yv1Var.q6);
                }
                yv1Var.L6();
                break;
            case 1:
                yv1Var.Ca(1);
                break;
            case 2:
                yv1Var.getMessagesController().y5(null, yv1Var.f.id);
                break;
            case 4:
                yv1Var.finishFragment();
                break;
            case 5:
                ys1 ys1Var = yv1Var.I0;
                if (ys1Var != null) {
                    ys1Var.callOnClick();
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
                yv1Var.showDialog(new au1(yv1Var, yv1Var.getParentActivity(), yv1Var, (byte) 0));
                break;
            case 14:
                yv1Var.o6();
                UndoView undoView = yv1Var.R3;
                if (undoView != null) {
                    undoView.j(75, 0L, null);
                    break;
                }
                break;
            case 16:
                hc7 hc7Var2 = yv1Var.C5;
                if (hc7Var2 != null && hc7Var2.d != null) {
                    yv1Var.Ca(0);
                    break;
                }
                break;
            case 17:
                yv1Var.M7(true);
                break;
            case 24:
                dc7 dc7Var = (dc7) yv1Var.c5.get(Integer.valueOf(yv1Var.e5));
                if (dc7Var == null) {
                    dc7Var = (dc7) yv1Var.L6[0].get(yv1Var.e5);
                }
                yv1Var.bd(dc7Var);
                break;
            default:
                d97 adapter = yv1Var.b2.getAdapter();
                adapter.x.c();
                adapter.M.clear();
                adapter.f();
                kf4 kf4Var = adapter.Z;
                if (kf4Var != null) {
                    kf4Var.O(false);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    @Override // fj5
    public final void e(k2d k2dVar) {
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
