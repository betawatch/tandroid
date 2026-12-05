// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hm1 implements nd, rj7, bv5, fv5, da9, j25, p02, v51, w51, og5, xv2, ResultCallback, jd9, gw1, mn4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;

    public /* synthetic */ hm1(bw1 bw1Var, byte b) {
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

    @Override // da9
    public final void b(ArrayList arrayList) {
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

    @Override // jd9
    public final boolean c(int i, View view) {
        bw1 bw1Var = this.b;
        boolean z = false;
        if (bw1Var.getParentActivity() != null) {
            a67 adapter = bw1Var.X1.getAdapter();
            if ((adapter.J != null || adapter.K != null) && i != 0) {
                a67 adapter2 = bw1Var.X1.getAdapter();
                if (adapter2.x0 != null && !adapter2.i0) {
                    return false;
                }
                Object J = bw1Var.X1.getAdapter().J(i - 1);
                if (J instanceof x57) {
                    x57 x57Var = (x57) J;
                    if (bw1Var.X1.getAdapter().K != null && sfc.h) {
                        bw1Var.a0.setFieldText("");
                        ns1 ns1Var = bw1Var.a0;
                        String str = x57Var.a;
                        TLRPC.Chat chat = bw1Var.e;
                        if (chat != null && chat.megagroup) {
                            z = true;
                        }
                        ns1Var.K1(null, str, true, z);
                        return true;
                    }
                } else if (J instanceof String) {
                    if (bw1Var.X1.getAdapter().K == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var.Da, bw1Var.getParentActivity());
                        String M0 = ag6.M0(R.string.AppName, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        qdVar.U = ag6.M0(2131752019, null);
                        alertDialog$Builder.j(ag6.M0(2131752056, null), new hm1(bw1Var, (byte) 24));
                        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                        bw1Var.showDialog(qdVar);
                        return true;
                    }
                    if (sfc.h) {
                        bw1Var.a0.setFieldText("");
                        ns1 ns1Var2 = bw1Var.a0;
                        String str2 = (String) J;
                        TLRPC.Chat chat2 = bw1Var.e;
                        if (chat2 != null && chat2.megagroup) {
                            z = true;
                        }
                        ns1Var2.K1(null, str2, true, z);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p02
    public final void d(boolean z, boolean z2) {
        bw1 bw1Var = this.b;
        bw1Var.b1.j(bw1Var.Ea.b(), z, z2);
    }

    @Override // og5
    public final void f(int i, ArrayList arrayList) {
        bw1 bw1Var = this.b;
        bw1Var.getMessagesController().l(bw1Var.e, bw1Var, arrayList, i, null, null, null);
        bw1Var.getMessagesController().f2(bw1Var.l6, bw1Var.f, bw1Var.e);
        bw1Var.Ad(true);
        bw1Var.Xc(true);
    }

    @Override // rj7
    public final void g(boolean z) {
        bw1 bw1Var = this.b;
        rt7 notificationCenter = bw1Var.getNotificationCenter();
        int i = rt7.s;
        notificationCenter.n(bw1Var, i);
        bw1Var.getNotificationCenter().k(i, new Object[0]);
        bw1Var.finishFragment();
        bw1Var.getNotificationCenter().k(rt7.L2, Long.valueOf(bw1Var.l6), bw1Var.f, bw1Var.e, Boolean.valueOf(z));
    }

    @Override // v51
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
            bw1Var.getMessagesController().v1(bw1Var.l6, bw1Var.c(), bw1Var.A1, true, new tn1(bw1Var, b2));
            return;
        }
        if (i == 4) {
            bw1Var.R4 = true;
            bw1Var.getMessagesController().v1(bw1Var.l6, bw1Var.c(), bw1Var.B1, false, new tn1(bw1Var, b));
            return;
        }
        if (i == 6) {
            bw1Var.x7(true);
            return;
        }
        if (i == 5) {
            bw1Var.x7(false);
        } else if (i == 0) {
            e51 e51Var = bw1Var.Y1;
            if (e51Var != null) {
                e51Var.U0(0, null);
            }
            bw1Var.ma();
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                i97 i97Var = bw1Var.x5;
                if (i97Var != null) {
                    i97Var.d(null, bw1Var.l6);
                }
                bw1Var.D6();
                break;
            case 1:
                bw1Var.ra(1);
                break;
            case 2:
                bw1Var.getMessagesController().u5(null, bw1Var.f.id);
                break;
            case 4:
                bw1Var.finishFragment();
                break;
            case 5:
                ss1 ss1Var = bw1Var.E0;
                if (ss1Var != null) {
                    ss1Var.callOnClick();
                    break;
                }
                break;
            case 6:
                bw1Var.finishFragment();
                break;
            case 10:
                bw1Var.getLocationController().k(bw1Var.l6);
                break;
            case 12:
                bw1Var.getClass();
                bw1Var.showDialog(new yt1(bw1Var, bw1Var.getParentActivity(), bw1Var));
                break;
            case 13:
                bw1Var.i6();
                UndoView undoView = bw1Var.N3;
                if (undoView != null) {
                    undoView.j(75, 0L, null);
                    break;
                }
                break;
            case 14:
                i97 i97Var2 = bw1Var.x5;
                if (i97Var2 != null && i97Var2.d != null) {
                    bw1Var.ra(0);
                    break;
                }
                break;
            case 15:
                bw1Var.D7(true);
                break;
            case 23:
                e97 e97Var = (e97) bw1Var.X4.get(Integer.valueOf(bw1Var.Z4));
                if (e97Var == null) {
                    e97Var = (e97) bw1Var.G6[0].get(bw1Var.Z4);
                }
                bw1Var.Jc(e97Var);
                break;
            default:
                a67 adapter = bw1Var.X1.getAdapter();
                adapter.x.c();
                adapter.J.clear();
                adapter.f();
                f67 f67Var = adapter.W;
                if (f67Var != null) {
                    f67Var.a(false);
                    break;
                }
                break;
        }
    }

    @Override // j25
    public final void o(int i) {
        this.b.M7(i);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        i14 i14Var = (i14) obj;
        bw1 bw1Var = this.b;
        zv1 zv1Var = bw1Var.Da;
        zv1Var.q(i14Var, zv1Var.g, bw1Var.h6 != 0, null, false);
    }

    @Override // mn4
    public final boolean run() {
        bw1 bw1Var = this.b;
        return bw1Var.h != null || bw1Var.Z7();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    @Override // og5
    public final void e(TLRPC.User user) {
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
