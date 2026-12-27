// default package

import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ao1 implements ve, ds7, j36, n36, bk9, rne, z95, m22, s71, t71, no5, ry2, ResultCallback, fn9, wx1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;

    public /* synthetic */ ao1(qx1 qx1Var, byte b) {
        this.a = b;
        this.b = qx1Var;
    }

    @Override // rne
    public final void a(View view, RectF rectF) {
        qx1 qx1Var = this.b;
        qx1Var.m1.f0(rectF.top - qx1Var.q1.getBackgroundTranslationY(), rectF.left, 0.0f, qx1Var.q1.getBackgroundSizeY());
    }

    @Override // ry2
    public final void b() {
        qx1 qx1Var = this.b;
        if (qx1Var.R3 != null || qx1Var.getParentActivity() == null) {
            return;
        }
        qx1Var.o6();
        qx1Var.R3.m(qx1Var.q6, qx1Var.f, 8);
    }

    @Override // bk9
    public final void c(ArrayList arrayList) {
        switch (this.a) {
            case 9:
                qx1 qx1Var = this.b;
                if (qx1Var.getParentActivity() != null && qx1Var.getParentActivity() != null) {
                    at1 at1Var = new at1(qx1Var, qx1Var, qx1Var.getParentActivity(), qx1Var.Na, arrayList);
                    boolean g8 = qx1Var.g8();
                    at1Var.j0 = g8;
                    at1Var.h = g8;
                    at1Var.q0 = false;
                    qx1Var.T5(false);
                    qx1Var.showDialog(at1Var);
                    break;
                }
                break;
            default:
                qx1 qx1Var2 = this.b;
                if (qx1Var2.getParentActivity() != null && qx1Var2.getParentActivity() != null) {
                    js1 js1Var = new js1(qx1Var2, qx1Var2, qx1Var2.getParentActivity(), qx1Var2.Na, arrayList);
                    boolean g82 = qx1Var2.g8();
                    js1Var.j0 = g82;
                    js1Var.h = g82;
                    js1Var.q0 = false;
                    qx1Var2.T5(false);
                    qx1Var2.showDialog(js1Var);
                    break;
                }
                break;
        }
    }

    @Override // s71
    public final void d(int i) {
        qx1 qx1Var = this.b;
        byte b = 1;
        if (i == 1) {
            qx1Var.ua();
            return;
        }
        if (i == 2) {
            qx1Var.ha();
            return;
        }
        byte b2 = 0;
        if (i == 3) {
            qx1Var.W4 = true;
            qx1Var.getMessagesController().z1(qx1Var.q6, qx1Var.c(), qx1Var.E1, true, new mp1(qx1Var, b2));
            return;
        }
        if (i == 4) {
            qx1Var.W4 = true;
            qx1Var.getMessagesController().z1(qx1Var.q6, qx1Var.c(), qx1Var.F1, false, new mp1(qx1Var, b));
            return;
        }
        if (i == 6) {
            qx1Var.G7(true);
            return;
        }
        if (i == 5) {
            qx1Var.G7(false);
        } else if (i == 0) {
            y61 y61Var = qx1Var.c2;
            if (y61Var != null) {
                y61Var.U0(0, null);
            }
            qx1Var.xa();
        }
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        qx1 qx1Var = this.b;
        boolean z = false;
        if (qx1Var.getParentActivity() != null) {
            ge7 adapter = qx1Var.b2.getAdapter();
            if ((adapter.M != null || adapter.N != null) && i != 0) {
                ge7 adapter2 = qx1Var.b2.getAdapter();
                if (adapter2.A0 != null && !adapter2.l0) {
                    return false;
                }
                Object J = qx1Var.b2.getAdapter().J(i - 1);
                if (J instanceof de7) {
                    de7 de7Var = (de7) J;
                    if (qx1Var.b2.getAdapter().N != null && abe.h) {
                        qx1Var.e0.setFieldText("");
                        du1 du1Var = qx1Var.e0;
                        String str = de7Var.a;
                        TLRPC.Chat chat = qx1Var.e;
                        if (chat != null && chat.megagroup) {
                            z = true;
                        }
                        du1Var.R1(null, str, true, z);
                        return true;
                    }
                } else if (J instanceof String) {
                    if (qx1Var.b2.getAdapter().N == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qx1Var.Na, qx1Var.getParentActivity());
                        String M0 = oo6.M0(R.string.AppName, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M0;
                        dfVar.X = oo6.M0(2131751985, null);
                        alertDialog$Builder.j(oo6.M0(2131752022, null), new ao1(qx1Var, (byte) 25));
                        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                        qx1Var.showDialog(dfVar);
                        return true;
                    }
                    if (abe.h) {
                        qx1Var.e0.setFieldText("");
                        du1 du1Var2 = qx1Var.e0;
                        String str2 = (String) J;
                        TLRPC.Chat chat2 = qx1Var.e;
                        if (chat2 != null && chat2.megagroup) {
                            z = true;
                        }
                        du1Var2.R1(null, str2, true, z);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // m22
    public final void f(boolean z, boolean z2) {
        qx1 qx1Var = this.b;
        qx1Var.f1.j(qx1Var.Oa.b(), z, z2);
    }

    @Override // no5
    public final void h(int i, ArrayList arrayList) {
        qx1 qx1Var = this.b;
        qx1Var.getMessagesController().l(qx1Var.e, qx1Var, arrayList, i, null, null, null);
        qx1Var.getMessagesController().j2(qx1Var.q6, qx1Var.f, qx1Var.e);
        qx1Var.Sd(true);
        qx1Var.pd(true);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        qx1 qx1Var = this.b;
        switch (b) {
            case 0:
                lh7 lh7Var = qx1Var.C5;
                if (lh7Var != null) {
                    lh7Var.d(null, qx1Var.q6);
                }
                qx1Var.L6();
                break;
            case 1:
                qx1Var.Ca(1);
                break;
            case 2:
                qx1Var.getMessagesController().A5(null, qx1Var.f.id);
                break;
            case 4:
                qx1Var.finishFragment();
                break;
            case 5:
                iu1 iu1Var = qx1Var.I0;
                if (iu1Var != null) {
                    iu1Var.callOnClick();
                    break;
                }
                break;
            case 6:
                qx1Var.finishFragment();
                break;
            case 11:
                qx1Var.getLocationController().k(qx1Var.q6);
                break;
            case 13:
                qx1Var.getClass();
                qx1Var.showDialog(new mv1(qx1Var, qx1Var.getParentActivity(), qx1Var));
                break;
            case 14:
                qx1Var.o6();
                UndoView undoView = qx1Var.R3;
                if (undoView != null) {
                    undoView.j(75, 0L, null);
                    break;
                }
                break;
            case 15:
                lh7 lh7Var2 = qx1Var.C5;
                if (lh7Var2 != null && lh7Var2.d != null) {
                    qx1Var.Ca(0);
                    break;
                }
                break;
            case 16:
                qx1Var.M7(true);
                break;
            case 24:
                hh7 hh7Var = (hh7) qx1Var.c5.get(Integer.valueOf(qx1Var.e5));
                if (hh7Var == null) {
                    hh7Var = (hh7) qx1Var.L6[0].get(qx1Var.e5);
                }
                qx1Var.Zc(hh7Var);
                break;
            default:
                ge7 adapter = qx1Var.b2.getAdapter();
                adapter.x.c();
                adapter.M.clear();
                adapter.f();
                le7 le7Var = adapter.Z;
                if (le7Var != null) {
                    le7Var.a(false);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        a64 a64Var = (a64) obj;
        qx1 qx1Var = this.b;
        ox1 ox1Var = qx1Var.Na;
        ox1Var.s(a64Var, ox1Var.g, qx1Var.m6 != 0, null, false);
    }

    @Override // ds7
    public final void p(boolean z) {
        qx1 qx1Var = this.b;
        q28 notificationCenter = qx1Var.getNotificationCenter();
        int i = q28.s;
        notificationCenter.n(qx1Var, i);
        qx1Var.getNotificationCenter().k(i, new Object[0]);
        qx1Var.finishFragment();
        qx1Var.getNotificationCenter().k(q28.L2, Long.valueOf(qx1Var.q6), qx1Var.f, qx1Var.e, Boolean.valueOf(z));
    }

    @Override // z95
    public final void r(int i) {
        this.b.V7(i);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    @Override // no5
    public final void g(TLRPC.User user) {
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
