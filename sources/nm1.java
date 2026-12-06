// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class nm1 implements td, xj7, gv5, kv5, ma9, p25, u02, a61, b61, ug5, cw2, ResultCallback, sd9, lw1, nn4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;

    public /* synthetic */ nm1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override // cw2
    public final void a() {
        gw1 gw1Var = this.b;
        if (gw1Var.N3 != null || gw1Var.getParentActivity() == null) {
            return;
        }
        gw1Var.i6();
        gw1Var.N3.m(gw1Var.l6, gw1Var.f, 8);
    }

    @Override // ma9
    public final void b(ArrayList arrayList) {
        switch (this.a) {
            case 9:
                gw1 gw1Var = this.b;
                if (gw1Var.getParentActivity() != null && gw1Var.getParentActivity() != null) {
                    or1 or1Var = new or1(gw1Var, gw1Var, gw1Var.getParentActivity(), gw1Var.Da, arrayList);
                    boolean X7 = gw1Var.X7();
                    or1Var.g0 = X7;
                    or1Var.h = X7;
                    or1Var.n0 = false;
                    gw1Var.M5(false);
                    gw1Var.showDialog(or1Var);
                    break;
                }
                break;
            default:
                gw1 gw1Var2 = this.b;
                if (gw1Var2.getParentActivity() != null && gw1Var2.getParentActivity() != null) {
                    tq1 tq1Var = new tq1(gw1Var2, gw1Var2, gw1Var2.getParentActivity(), gw1Var2.Da, arrayList);
                    boolean X72 = gw1Var2.X7();
                    tq1Var.g0 = X72;
                    tq1Var.h = X72;
                    tq1Var.n0 = false;
                    gw1Var2.M5(false);
                    gw1Var2.showDialog(tq1Var);
                    break;
                }
                break;
        }
    }

    @Override // a61
    public final void c(int i) {
        gw1 gw1Var = this.b;
        byte b = 1;
        if (i == 1) {
            gw1Var.ja();
            return;
        }
        if (i == 2) {
            gw1Var.W9();
            return;
        }
        byte b2 = 0;
        if (i == 3) {
            gw1Var.R4 = true;
            gw1Var.getMessagesController().v1(gw1Var.l6, gw1Var.c(), gw1Var.A1, true, new zn1(gw1Var, b2));
            return;
        }
        if (i == 4) {
            gw1Var.R4 = true;
            gw1Var.getMessagesController().v1(gw1Var.l6, gw1Var.c(), gw1Var.B1, false, new zn1(gw1Var, b));
            return;
        }
        if (i == 6) {
            gw1Var.x7(true);
            return;
        }
        if (i == 5) {
            gw1Var.x7(false);
        } else if (i == 0) {
            j51 j51Var = gw1Var.Y1;
            if (j51Var != null) {
                j51Var.U0(0, null);
            }
            gw1Var.ma();
        }
    }

    @Override // sd9
    public final boolean d(int i, View view) {
        gw1 gw1Var = this.b;
        boolean z = false;
        if (gw1Var.getParentActivity() != null) {
            g67 adapter = gw1Var.X1.getAdapter();
            if ((adapter.J != null || adapter.K != null) && i != 0) {
                g67 adapter2 = gw1Var.X1.getAdapter();
                if (adapter2.x0 != null && !adapter2.i0) {
                    return false;
                }
                Object J = gw1Var.X1.getAdapter().J(i - 1);
                if (J instanceof d67) {
                    d67 d67Var = (d67) J;
                    if (gw1Var.X1.getAdapter().K != null && zfc.h) {
                        gw1Var.a0.setFieldText("");
                        ts1 ts1Var = gw1Var.a0;
                        String str = d67Var.a;
                        TLRPC.Chat chat = gw1Var.e;
                        if (chat != null && chat.megagroup) {
                            z = true;
                        }
                        ts1Var.K1(null, str, true, z);
                        return true;
                    }
                } else if (J instanceof String) {
                    if (gw1Var.X1.getAdapter().K == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gw1Var.Da, gw1Var.getParentActivity());
                        String M0 = fg6.M0(R.string.AppName, null);
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.S = M0;
                        wdVar.U = fg6.M0(2131752020, null);
                        alertDialog$Builder.j(fg6.M0(2131752057, null), new nm1(gw1Var, (byte) 24));
                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                        gw1Var.showDialog(wdVar);
                        return true;
                    }
                    if (zfc.h) {
                        gw1Var.a0.setFieldText("");
                        ts1 ts1Var2 = gw1Var.a0;
                        String str2 = (String) J;
                        TLRPC.Chat chat2 = gw1Var.e;
                        if (chat2 != null && chat2.megagroup) {
                            z = true;
                        }
                        ts1Var2.K1(null, str2, true, z);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // u02
    public final void e(boolean z, boolean z2) {
        gw1 gw1Var = this.b;
        gw1Var.b1.j(gw1Var.Ea.b(), z, z2);
    }

    @Override // ug5
    public final void g(int i, ArrayList arrayList) {
        gw1 gw1Var = this.b;
        gw1Var.getMessagesController().l(gw1Var.e, gw1Var, arrayList, i, null, null, null);
        gw1Var.getMessagesController().f2(gw1Var.l6, gw1Var.f, gw1Var.e);
        gw1Var.Bd(true);
        gw1Var.Yc(true);
    }

    @Override // xj7
    public final void i(boolean z) {
        gw1 gw1Var = this.b;
        yt7 notificationCenter = gw1Var.getNotificationCenter();
        int i = yt7.s;
        notificationCenter.n(gw1Var, i);
        gw1Var.getNotificationCenter().k(i, new Object[0]);
        gw1Var.finishFragment();
        gw1Var.getNotificationCenter().k(yt7.L2, Long.valueOf(gw1Var.l6), gw1Var.f, gw1Var.e, Boolean.valueOf(z));
    }

    @Override // p25
    public final void j(int i) {
        this.b.M7(i);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        m14 m14Var = (m14) obj;
        gw1 gw1Var = this.b;
        ew1 ew1Var = gw1Var.Da;
        ew1Var.r(m14Var, ew1Var.g, gw1Var.h6 != 0, null, false);
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                o97 o97Var = gw1Var.x5;
                if (o97Var != null) {
                    o97Var.d(null, gw1Var.l6);
                }
                gw1Var.D6();
                break;
            case 1:
                gw1Var.ra(1);
                break;
            case 2:
                gw1Var.getMessagesController().u5(null, gw1Var.f.id);
                break;
            case 4:
                gw1Var.finishFragment();
                break;
            case 5:
                ys1 ys1Var = gw1Var.E0;
                if (ys1Var != null) {
                    ys1Var.callOnClick();
                    break;
                }
                break;
            case 6:
                gw1Var.finishFragment();
                break;
            case 10:
                gw1Var.getLocationController().k(gw1Var.l6);
                break;
            case 12:
                gw1Var.getClass();
                gw1Var.showDialog(new du1(gw1Var, gw1Var.getParentActivity(), gw1Var));
                break;
            case 13:
                gw1Var.i6();
                UndoView undoView = gw1Var.N3;
                if (undoView != null) {
                    undoView.j(75, 0L, null);
                    break;
                }
                break;
            case 14:
                o97 o97Var2 = gw1Var.x5;
                if (o97Var2 != null && o97Var2.d != null) {
                    gw1Var.ra(0);
                    break;
                }
                break;
            case 15:
                gw1Var.D7(true);
                break;
            case 23:
                k97 k97Var = (k97) gw1Var.X4.get(Integer.valueOf(gw1Var.Z4));
                if (k97Var == null) {
                    k97Var = (k97) gw1Var.G6[0].get(gw1Var.Z4);
                }
                gw1Var.Kc(k97Var);
                break;
            default:
                g67 adapter = gw1Var.X1.getAdapter();
                adapter.x.c();
                adapter.J.clear();
                adapter.f();
                l67 l67Var = adapter.W;
                if (l67Var != null) {
                    l67Var.a(false);
                    break;
                }
                break;
        }
    }

    @Override // nn4
    public final boolean run() {
        gw1 gw1Var = this.b;
        return gw1Var.h != null || gw1Var.Z7();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    @Override // ug5
    public final void f(TLRPC.User user) {
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
