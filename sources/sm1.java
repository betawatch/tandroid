// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sm1 implements vd, dl7, kw5, ow5, sb9, u35, y02, f61, g61, yh5, hw2, ResultCallback, xe9, pw1, sn4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw1 b;

    public /* synthetic */ sm1(kw1 kw1Var, byte b) {
        this.a = b;
        this.b = kw1Var;
    }

    @Override // hw2
    public final void a() {
        kw1 kw1Var = this.b;
        if (kw1Var.N3 != null || kw1Var.getParentActivity() == null) {
            return;
        }
        kw1Var.i6();
        kw1Var.N3.m(kw1Var.l6, kw1Var.f, 8);
    }

    @Override // sb9
    public final void b(ArrayList arrayList) {
        switch (this.a) {
            case 9:
                kw1 kw1Var = this.b;
                if (kw1Var.getParentActivity() != null && kw1Var.getParentActivity() != null) {
                    tr1 tr1Var = new tr1(kw1Var, kw1Var, kw1Var.getParentActivity(), kw1Var.Da, arrayList);
                    boolean X7 = kw1Var.X7();
                    tr1Var.g0 = X7;
                    tr1Var.h = X7;
                    tr1Var.n0 = false;
                    kw1Var.M5(false);
                    kw1Var.showDialog(tr1Var);
                    break;
                }
                break;
            default:
                kw1 kw1Var2 = this.b;
                if (kw1Var2.getParentActivity() != null && kw1Var2.getParentActivity() != null) {
                    yq1 yq1Var = new yq1(kw1Var2, kw1Var2, kw1Var2.getParentActivity(), kw1Var2.Da, arrayList);
                    boolean X72 = kw1Var2.X7();
                    yq1Var.g0 = X72;
                    yq1Var.h = X72;
                    yq1Var.n0 = false;
                    kw1Var2.M5(false);
                    kw1Var2.showDialog(yq1Var);
                    break;
                }
                break;
        }
    }

    @Override // f61
    public final void c(int i) {
        kw1 kw1Var = this.b;
        byte b = 1;
        if (i == 1) {
            kw1Var.ja();
            return;
        }
        if (i == 2) {
            kw1Var.W9();
            return;
        }
        byte b2 = 0;
        if (i == 3) {
            kw1Var.R4 = true;
            kw1Var.getMessagesController().v1(kw1Var.l6, kw1Var.c(), kw1Var.A1, true, new eo1(kw1Var, b2));
            return;
        }
        if (i == 4) {
            kw1Var.R4 = true;
            kw1Var.getMessagesController().v1(kw1Var.l6, kw1Var.c(), kw1Var.B1, false, new eo1(kw1Var, b));
            return;
        }
        if (i == 6) {
            kw1Var.x7(true);
            return;
        }
        if (i == 5) {
            kw1Var.x7(false);
        } else if (i == 0) {
            o51 o51Var = kw1Var.Y1;
            if (o51Var != null) {
                o51Var.U0(0, null);
            }
            kw1Var.ma();
        }
    }

    @Override // xe9
    public final boolean d(int i, View view) {
        kw1 kw1Var = this.b;
        boolean z = false;
        if (kw1Var.getParentActivity() != null) {
            k77 adapter = kw1Var.X1.getAdapter();
            if ((adapter.J != null || adapter.K != null) && i != 0) {
                k77 adapter2 = kw1Var.X1.getAdapter();
                if (adapter2.x0 != null && !adapter2.i0) {
                    return false;
                }
                Object J = kw1Var.X1.getAdapter().J(i - 1);
                if (J instanceof h77) {
                    h77 h77Var = (h77) J;
                    if (kw1Var.X1.getAdapter().K != null && tgc.h) {
                        kw1Var.a0.setFieldText("");
                        ys1 ys1Var = kw1Var.a0;
                        String str = h77Var.a;
                        TLRPC.Chat chat = kw1Var.e;
                        if (chat != null && chat.megagroup) {
                            z = true;
                        }
                        ys1Var.K1(null, str, true, z);
                        return true;
                    }
                } else if (J instanceof String) {
                    if (kw1Var.X1.getAdapter().K == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kw1Var.Da, kw1Var.getParentActivity());
                        String M0 = kh6.M0(R.string.AppName, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = kh6.M0(2131752020, null);
                        alertDialog$Builder.j(kh6.M0(2131752057, null), new sm1(kw1Var, (byte) 24));
                        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                        kw1Var.showDialog(deVar);
                        return true;
                    }
                    if (tgc.h) {
                        kw1Var.a0.setFieldText("");
                        ys1 ys1Var2 = kw1Var.a0;
                        String str2 = (String) J;
                        TLRPC.Chat chat2 = kw1Var.e;
                        if (chat2 != null && chat2.megagroup) {
                            z = true;
                        }
                        ys1Var2.K1(null, str2, true, z);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // y02
    public final void e(boolean z, boolean z2) {
        kw1 kw1Var = this.b;
        kw1Var.b1.j(kw1Var.Ea.b(), z, z2);
    }

    @Override // dl7
    public final void g(boolean z) {
        kw1 kw1Var = this.b;
        dv7 notificationCenter = kw1Var.getNotificationCenter();
        int i = dv7.s;
        notificationCenter.n(kw1Var, i);
        kw1Var.getNotificationCenter().k(i, new Object[0]);
        kw1Var.finishFragment();
        kw1Var.getNotificationCenter().k(dv7.L2, Long.valueOf(kw1Var.l6), kw1Var.f, kw1Var.e, Boolean.valueOf(z));
    }

    @Override // yh5
    public final void h(int i, ArrayList arrayList) {
        kw1 kw1Var = this.b;
        kw1Var.getMessagesController().l(kw1Var.e, kw1Var, arrayList, i, null, null, null);
        kw1Var.getMessagesController().f2(kw1Var.l6, kw1Var.f, kw1Var.e);
        kw1Var.Bd(true);
        kw1Var.Yc(true);
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                ta7 ta7Var = kw1Var.x5;
                if (ta7Var != null) {
                    ta7Var.d(null, kw1Var.l6);
                }
                kw1Var.D6();
                break;
            case 1:
                kw1Var.ra(1);
                break;
            case 2:
                kw1Var.getMessagesController().u5(null, kw1Var.f.id);
                break;
            case 4:
                kw1Var.finishFragment();
                break;
            case 5:
                dt1 dt1Var = kw1Var.E0;
                if (dt1Var != null) {
                    dt1Var.callOnClick();
                    break;
                }
                break;
            case 6:
                kw1Var.finishFragment();
                break;
            case 10:
                kw1Var.getLocationController().k(kw1Var.l6);
                break;
            case 12:
                kw1Var.getClass();
                kw1Var.showDialog(new hu1(kw1Var, kw1Var.getParentActivity(), kw1Var));
                break;
            case 13:
                kw1Var.i6();
                UndoView undoView = kw1Var.N3;
                if (undoView != null) {
                    undoView.j(75, 0L, null);
                    break;
                }
                break;
            case 14:
                ta7 ta7Var2 = kw1Var.x5;
                if (ta7Var2 != null && ta7Var2.d != null) {
                    kw1Var.ra(0);
                    break;
                }
                break;
            case 15:
                kw1Var.D7(true);
                break;
            case 23:
                pa7 pa7Var = (pa7) kw1Var.X4.get(Integer.valueOf(kw1Var.Z4));
                if (pa7Var == null) {
                    pa7Var = (pa7) kw1Var.G6[0].get(kw1Var.Z4);
                }
                kw1Var.Kc(pa7Var);
                break;
            default:
                k77 adapter = kw1Var.X1.getAdapter();
                adapter.x.c();
                adapter.J.clear();
                adapter.f();
                p77 p77Var = adapter.W;
                if (p77Var != null) {
                    p77Var.a(false);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        r14 r14Var = (r14) obj;
        kw1 kw1Var = this.b;
        iw1 iw1Var = kw1Var.Da;
        iw1Var.r(r14Var, iw1Var.g, kw1Var.h6 != 0, null, false);
    }

    @Override // u35
    public final void p(int i) {
        this.b.M7(i);
    }

    @Override // sn4
    public final boolean run() {
        kw1 kw1Var = this.b;
        return kw1Var.h != null || kw1Var.Z7();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    @Override // yh5
    public final void f(TLRPC.User user) {
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
