// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fm1 implements mb2, md, gj7, su5, wu5, v89, a25, p02, u51, v51, ResultCallback, cc9, gg5, xv2, gw1, cn4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;

    public /* synthetic */ fm1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override // xv2
    public final void a() {
        bw1 bw1Var = this.b;
        if (bw1Var.N3 != null || bw1Var.getParentActivity() == null) {
            return;
        }
        bw1Var.i6();
        bw1Var.N3.m(bw1Var.l6, bw1Var.f, 8);
    }

    @Override // mb2
    public final void b(TLRPC.Document document) {
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.r8(document);
                break;
            default:
                bw1Var.s8(document);
                break;
        }
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        bw1 bw1Var = this.b;
        boolean z = false;
        if (bw1Var.getParentActivity() != null) {
            p57 adapter = bw1Var.X1.getAdapter();
            if ((adapter.J != null || adapter.K != null) && i != 0) {
                p57 adapter2 = bw1Var.X1.getAdapter();
                if (adapter2.x0 != null && !adapter2.i0) {
                    return false;
                }
                Object J = bw1Var.X1.getAdapter().J(i - 1);
                if (J instanceof m57) {
                    m57 m57Var = (m57) J;
                    if (bw1Var.X1.getAdapter().K != null && dec.h) {
                        bw1Var.a0.setFieldText("");
                        ns1 ns1Var = bw1Var.a0;
                        String str = m57Var.a;
                        TLRPC.Chat chat = bw1Var.e;
                        if (chat != null && chat.megagroup) {
                            z = true;
                        }
                        ns1Var.L1(null, str, true, z);
                        return true;
                    }
                } else if (J instanceof String) {
                    if (bw1Var.X1.getAdapter().K == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var.Da, bw1Var.getParentActivity());
                        String M0 = pf6.M0(R.string.AppName, null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = M0;
                        pdVar.U = pf6.M0(2131752019, null);
                        alertDialog$Builder.j(pf6.M0(2131752056, null), new fm1(bw1Var, (byte) 22));
                        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                        bw1Var.showDialog(pdVar);
                        return true;
                    }
                    if (dec.h) {
                        bw1Var.a0.setFieldText("");
                        ns1 ns1Var2 = bw1Var.a0;
                        String str2 = (String) J;
                        TLRPC.Chat chat2 = bw1Var.e;
                        if (chat2 != null && chat2.megagroup) {
                            z = true;
                        }
                        ns1Var2.L1(null, str2, true, z);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // v89
    public final void d(ArrayList arrayList) {
        switch (this.a) {
            case 9:
                bw1 bw1Var = this.b;
                if (bw1Var.getParentActivity() != null && bw1Var.getParentActivity() != null) {
                    ir1 ir1Var = new ir1(bw1Var, bw1Var, bw1Var.getParentActivity(), bw1Var.Da, arrayList);
                    boolean X7 = bw1Var.X7();
                    ir1Var.g0 = X7;
                    ir1Var.h = X7;
                    ir1Var.n0 = false;
                    bw1Var.M5(false);
                    bw1Var.showDialog(ir1Var);
                    break;
                }
                break;
            default:
                bw1 bw1Var2 = this.b;
                if (bw1Var2.getParentActivity() != null && bw1Var2.getParentActivity() != null) {
                    nq1 nq1Var = new nq1(bw1Var2, bw1Var2, bw1Var2.getParentActivity(), bw1Var2.Da, arrayList);
                    boolean X72 = bw1Var2.X7();
                    nq1Var.g0 = X72;
                    nq1Var.h = X72;
                    nq1Var.n0 = false;
                    bw1Var2.M5(false);
                    bw1Var2.showDialog(nq1Var);
                    break;
                }
                break;
        }
    }

    @Override // p02
    public final void e(boolean z, boolean z2) {
        bw1 bw1Var = this.b;
        bw1Var.b1.j(bw1Var.Ea.b(), z, z2);
    }

    @Override // gg5
    public final void g(int i, ArrayList arrayList) {
        bw1 bw1Var = this.b;
        bw1Var.getMessagesController().l(bw1Var.e, bw1Var, arrayList, i, null, null, null);
        bw1Var.getMessagesController().f2(bw1Var.l6, bw1Var.f, bw1Var.e);
        bw1Var.zd(true);
        bw1Var.Wc(true);
    }

    @Override // u51
    public final void h(int i) {
        bw1 bw1Var = this.b;
        byte b = 1;
        if (i == 1) {
            bw1Var.ja();
            return;
        }
        if (i == 2) {
            bw1Var.W9();
            return;
        }
        byte b2 = 0;
        if (i == 3) {
            bw1Var.R4 = true;
            bw1Var.getMessagesController().v1(bw1Var.l6, bw1Var.c(), bw1Var.A1, true, new un1(bw1Var, b2));
            return;
        }
        if (i == 4) {
            bw1Var.R4 = true;
            bw1Var.getMessagesController().v1(bw1Var.l6, bw1Var.c(), bw1Var.B1, false, new un1(bw1Var, b));
            return;
        }
        if (i == 6) {
            bw1Var.x7(true);
            return;
        }
        if (i == 5) {
            bw1Var.x7(false);
        } else if (i == 0) {
            d51 d51Var = bw1Var.Y1;
            if (d51Var != null) {
                d51Var.U0(0, null);
            }
            bw1Var.ma();
        }
    }

    @Override // gj7
    public final void i(boolean z) {
        bw1 bw1Var = this.b;
        es7 notificationCenter = bw1Var.getNotificationCenter();
        int i = es7.s;
        notificationCenter.n(bw1Var, i);
        bw1Var.getNotificationCenter().k(i, new Object[0]);
        bw1Var.finishFragment();
        bw1Var.getNotificationCenter().k(es7.J2, Long.valueOf(bw1Var.l6), bw1Var.f, bw1Var.e, Boolean.valueOf(z));
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 2:
                x87 x87Var = bw1Var.x5;
                if (x87Var != null) {
                    x87Var.d(null, bw1Var.l6);
                }
                bw1Var.D6();
                break;
            case 3:
                bw1Var.ra(1);
                break;
            case 4:
                bw1Var.getMessagesController().s5(null, bw1Var.f.id);
                break;
            case 5:
            case 7:
            case 8:
            case 9:
            case 12:
            case 14:
            case 17:
            case 18:
            default:
                p57 adapter = bw1Var.X1.getAdapter();
                adapter.x.c();
                adapter.J.clear();
                adapter.f();
                u57 u57Var = adapter.W;
                if (u57Var != null) {
                    u57Var.a(false);
                    break;
                }
                break;
            case 6:
                bw1Var.finishFragment();
                break;
            case 10:
                bw1Var.getClass();
                bw1Var.showDialog(new yt1(bw1Var, bw1Var.getParentActivity(), bw1Var));
                break;
            case 11:
                bw1Var.i6();
                UndoView undoView = bw1Var.N3;
                if (undoView != null) {
                    undoView.j(75, 0L, null);
                    break;
                }
                break;
            case 13:
                bw1Var.getLocationController().k(bw1Var.l6);
                break;
            case 15:
                x87 x87Var2 = bw1Var.x5;
                if (x87Var2 != null && x87Var2.d != null) {
                    bw1Var.ra(0);
                    break;
                }
                break;
            case 16:
                bw1Var.D7(true);
                break;
            case 19:
                t87 t87Var = (t87) bw1Var.X4.get(Integer.valueOf(bw1Var.Z4));
                if (t87Var == null) {
                    t87Var = (t87) bw1Var.G6[0].get(bw1Var.Z4);
                }
                bw1Var.Jc(t87Var);
                break;
        }
    }

    @Override // a25
    public final void o(int i) {
        this.b.M7(i);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        h14 h14Var = (h14) obj;
        bw1 bw1Var = this.b;
        zv1 zv1Var = bw1Var.Da;
        zv1Var.q(h14Var, zv1Var.g, bw1Var.h6 != 0, null, false);
    }

    @Override // cn4
    public final boolean run() {
        bw1 bw1Var = this.b;
        return bw1Var.h != null || bw1Var.Z7();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    @Override // gg5
    public final void f(TLRPC.User user) {
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
