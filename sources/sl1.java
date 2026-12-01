// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sl1 implements za2, ed, mi7, xt5, bu5, d89, f15, c02, i51, j51, ResultCallback, kb9, lf5, ev2, tv1, im4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;

    public /* synthetic */ sl1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override // ev2
    public final void a() {
        ov1 ov1Var = this.b;
        if (ov1Var.N3 != null || ov1Var.getParentActivity() == null) {
            return;
        }
        ov1Var.i6();
        ov1Var.N3.m(ov1Var.l6, ov1Var.f, 8);
    }

    @Override // za2
    public final void b(TLRPC.Document document) {
        byte b = this.a;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.r8(document);
                break;
            default:
                ov1Var.s8(document);
                break;
        }
    }

    @Override // kb9
    public final boolean c(int i, View view) {
        ov1 ov1Var = this.b;
        boolean z = false;
        if (ov1Var.getParentActivity() != null) {
            v47 adapter = ov1Var.X1.getAdapter();
            if ((adapter.J != null || adapter.K != null) && i != 0) {
                v47 adapter2 = ov1Var.X1.getAdapter();
                if (adapter2.x0 != null && !adapter2.i0) {
                    return false;
                }
                Object J = ov1Var.X1.getAdapter().J(i - 1);
                if (J instanceof s47) {
                    s47 s47Var = (s47) J;
                    if (ov1Var.X1.getAdapter().K != null && idc.h) {
                        ov1Var.a0.setFieldText("");
                        as1 as1Var = ov1Var.a0;
                        String str = s47Var.a;
                        TLRPC.Chat chat = ov1Var.e;
                        if (chat != null && chat.megagroup) {
                            z = true;
                        }
                        as1Var.L1(null, str, true, z);
                        return true;
                    }
                } else if (J instanceof String) {
                    if (ov1Var.X1.getAdapter().K == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ov1Var.Da, ov1Var.getParentActivity());
                        String M0 = ue6.M0(R.string.AppName, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = ue6.M0(2131752019, null);
                        alertDialog$Builder.j(ue6.M0(2131752056, null), new sl1(ov1Var, (byte) 22));
                        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                        ov1Var.showDialog(hdVar);
                        return true;
                    }
                    if (idc.h) {
                        ov1Var.a0.setFieldText("");
                        as1 as1Var2 = ov1Var.a0;
                        String str2 = (String) J;
                        TLRPC.Chat chat2 = ov1Var.e;
                        if (chat2 != null && chat2.megagroup) {
                            z = true;
                        }
                        as1Var2.L1(null, str2, true, z);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // d89
    public final void d(ArrayList arrayList) {
        switch (this.a) {
            case 9:
                ov1 ov1Var = this.b;
                if (ov1Var.getParentActivity() != null && ov1Var.getParentActivity() != null) {
                    vq1 vq1Var = new vq1(ov1Var, ov1Var, ov1Var.getParentActivity(), ov1Var.Da, arrayList);
                    boolean X7 = ov1Var.X7();
                    vq1Var.g0 = X7;
                    vq1Var.h = X7;
                    vq1Var.n0 = false;
                    ov1Var.M5(false);
                    ov1Var.showDialog(vq1Var);
                    break;
                }
                break;
            default:
                ov1 ov1Var2 = this.b;
                if (ov1Var2.getParentActivity() != null && ov1Var2.getParentActivity() != null) {
                    aq1 aq1Var = new aq1(ov1Var2, ov1Var2, ov1Var2.getParentActivity(), ov1Var2.Da, arrayList);
                    boolean X72 = ov1Var2.X7();
                    aq1Var.g0 = X72;
                    aq1Var.h = X72;
                    aq1Var.n0 = false;
                    ov1Var2.M5(false);
                    ov1Var2.showDialog(aq1Var);
                    break;
                }
                break;
        }
    }

    @Override // c02
    public final void e(boolean z, boolean z2) {
        ov1 ov1Var = this.b;
        ov1Var.b1.j(ov1Var.Ea.b(), z, z2);
    }

    @Override // lf5
    public final void g(int i, ArrayList arrayList) {
        ov1 ov1Var = this.b;
        ov1Var.getMessagesController().l(ov1Var.e, ov1Var, arrayList, i, null, null, null);
        ov1Var.getMessagesController().f2(ov1Var.l6, ov1Var.f, ov1Var.e);
        ov1Var.yd(true);
        ov1Var.Vc(true);
    }

    @Override // i51
    public final void h(int i) {
        ov1 ov1Var = this.b;
        byte b = 1;
        if (i == 1) {
            ov1Var.ja();
            return;
        }
        if (i == 2) {
            ov1Var.W9();
            return;
        }
        byte b2 = 0;
        if (i == 3) {
            ov1Var.R4 = true;
            ov1Var.getMessagesController().v1(ov1Var.l6, ov1Var.c(), ov1Var.A1, true, new hn1(ov1Var, b2));
            return;
        }
        if (i == 4) {
            ov1Var.R4 = true;
            ov1Var.getMessagesController().v1(ov1Var.l6, ov1Var.c(), ov1Var.B1, false, new hn1(ov1Var, b));
            return;
        }
        if (i == 6) {
            ov1Var.x7(true);
            return;
        }
        if (i == 5) {
            ov1Var.x7(false);
        } else if (i == 0) {
            r41 r41Var = ov1Var.Y1;
            if (r41Var != null) {
                r41Var.U0(0, null);
            }
            ov1Var.ma();
        }
    }

    @Override // mi7
    public final void i(boolean z) {
        ov1 ov1Var = this.b;
        or7 notificationCenter = ov1Var.getNotificationCenter();
        int i = or7.s;
        notificationCenter.n(ov1Var, i);
        ov1Var.getNotificationCenter().k(i, new Object[0]);
        ov1Var.finishFragment();
        ov1Var.getNotificationCenter().k(or7.J2, Long.valueOf(ov1Var.l6), ov1Var.f, ov1Var.e, Boolean.valueOf(z));
    }

    @Override // f15
    public final void o(int i) {
        this.b.M7(i);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        m04 m04Var = (m04) obj;
        ov1 ov1Var = this.b;
        mv1 mv1Var = ov1Var.Da;
        mv1Var.q(m04Var, mv1Var.g, ov1Var.h6 != 0, null, false);
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        ov1 ov1Var = this.b;
        switch (b) {
            case 2:
                d87 d87Var = ov1Var.x5;
                if (d87Var != null) {
                    d87Var.d(null, ov1Var.l6);
                }
                ov1Var.D6();
                break;
            case 3:
                ov1Var.ra(1);
                break;
            case 4:
                ov1Var.getMessagesController().t5(null, ov1Var.f.id);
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
                v47 adapter = ov1Var.X1.getAdapter();
                adapter.x.c();
                adapter.J.clear();
                adapter.f();
                a57 a57Var = adapter.W;
                if (a57Var != null) {
                    a57Var.a(false);
                    break;
                }
                break;
            case 6:
                ov1Var.finishFragment();
                break;
            case 10:
                ov1Var.getClass();
                ov1Var.showDialog(new lt1(ov1Var, ov1Var.getParentActivity(), ov1Var));
                break;
            case 11:
                ov1Var.i6();
                UndoView undoView = ov1Var.N3;
                if (undoView != null) {
                    undoView.j(75, 0L, null);
                    break;
                }
                break;
            case 13:
                ov1Var.getLocationController().k(ov1Var.l6);
                break;
            case 15:
                d87 d87Var2 = ov1Var.x5;
                if (d87Var2 != null && d87Var2.d != null) {
                    ov1Var.ra(0);
                    break;
                }
                break;
            case 16:
                ov1Var.D7(true);
                break;
            case 19:
                z77 z77Var = (z77) ov1Var.X4.get(Integer.valueOf(ov1Var.Z4));
                if (z77Var == null) {
                    z77Var = (z77) ov1Var.G6[0].get(ov1Var.Z4);
                }
                ov1Var.Ic(z77Var);
                break;
        }
    }

    @Override // im4
    public final boolean run() {
        ov1 ov1Var = this.b;
        return ov1Var.h != null || ov1Var.Z7();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    @Override // lf5
    public final void f(TLRPC.User user) {
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
