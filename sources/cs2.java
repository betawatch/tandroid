// default package

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cs2 implements wvc, i68, xvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ns2 b;

    public /* synthetic */ cs2(ns2 ns2Var, byte b) {
        this.a = b;
        this.b = ns2Var;
    }

    @Override // i68
    public final cod J0(View view, cod codVar) {
        znd zndVar = codVar.a;
        u16 f = zndVar.f(527);
        ns2 ns2Var = this.b;
        ns2Var.M1 = f;
        ns2Var.N1 = zndVar.f(519);
        ns2Var.y1.j(cm.M(56.0f) + ns2Var.M1.b, ns2Var.M1.d, false);
        ns2Var.A1.invalidate();
        return cod.b;
    }

    @Override // xvc
    public final Boolean e(zqc zqcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        int i = ns2.O1;
        Object obj = zqcVar.H;
        boolean z4 = obj instanceof TLRPC.Chat;
        ns2 ns2Var = this.b;
        boolean z5 = true;
        if (!z4) {
            if (obj instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) obj;
                long j2 = user.id;
                boolean v = muc.v(user);
                TLRPC.Chat chat = ns2Var.o1;
                z = chat != null && ((user.bot && user.bot_can_edit) || dg2.y(27, chat));
                j = j2;
                z2 = v;
                z3 = false;
            }
            z5 = false;
            return Boolean.valueOf(z5);
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) obj;
        long j3 = -chat2.id;
        boolean V = dg2.V(chat2);
        TLRPC.Chat chat3 = ns2Var.o1;
        z = chat3 != null && (chat2.creator || dg2.y(27, chat3));
        j = j3;
        z3 = V;
        z2 = false;
        if (z) {
            y56 I = y56.I(ns2Var.c, null, view);
            I.b(R.drawable.msg_cancel, on6.M0(2131751874, null), new fo1(ns2Var, z2, z3, j, (byte) 2), true);
            I.Z(ns2Var.t1.d.b1(view, true));
            I.c0();
            return Boolean.valueOf(z5);
        }
        z5 = false;
        return Boolean.valueOf(z5);
    }

    @Override // wvc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        long j;
        TLRPC.Chat chat;
        byte b = this.a;
        ns2 ns2Var = this.b;
        zqc zqcVar = (zqc) obj;
        View view = (View) obj2;
        switch (b) {
            case 0:
                ns2Var.B0(zqcVar);
                break;
            case 1:
            default:
                int i = ns2.O1;
                ns2Var.x0(zqcVar);
                break;
            case 2:
                int i2 = ns2.O1;
                ns2Var.B0(zqcVar);
                break;
            case 3:
                int i3 = ns2.O1;
                e eVar = ns2Var.s1;
                if (!ns2Var.x0(zqcVar)) {
                    int i4 = zqcVar.d;
                    boolean z = false;
                    if (i4 != 101) {
                        if (i4 != 100) {
                            Object obj3 = zqcVar.H;
                            if (obj3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                                z = dg2.V(chat2);
                                j = -chat2.id;
                                chat = chat2;
                            } else if (obj3 instanceof TLRPC.User) {
                                j = ((TLRPC.User) obj3).id;
                                chat = null;
                            }
                            int b2 = ws2.b(ns2Var.a, j);
                            if (b2 != 1 && b2 != 2) {
                                if (b2 != 3) {
                                    if (b2 == 4) {
                                        xv2.v(null, z ? 2131751889 : 2131751886, new d51((FrameLayout) ns2Var.b, ns2Var.K0), R.raw.e_hand_2, 36);
                                        break;
                                    }
                                } else {
                                    d86 d86Var = new d86(ns2Var.getContext(), chat, null, ns2Var.s1, ns2Var.K0);
                                    d86Var.r1 = new d51((FrameLayout) ns2Var.b, ns2Var.K0);
                                    d86Var.show();
                                    break;
                                }
                            } else {
                                if (eVar instanceof zw1) {
                                    zw1 zw1Var = (zw1) eVar;
                                    TLRPC.Chat chat3 = zw1Var.e;
                                    TLRPC.User j2 = zw1Var.j();
                                    if ((chat3 != null && chat3.id == (-j)) || (j2 != null && j2.id == j)) {
                                        ns2Var.dismiss();
                                        break;
                                    }
                                }
                                Bundle bundle = new Bundle();
                                if (j > 0) {
                                    bundle.putLong("user_id", j);
                                } else {
                                    bundle.putLong("chat_id", -j);
                                }
                                if (!dg2.c0(chat)) {
                                    eVar.presentFragment(new zw1(bundle));
                                } else if (dg2.a(chat)) {
                                    zw1 zw1Var2 = new zw1(bundle);
                                    lw4.a(zw1Var2, rr7.a(j, ep7.s1(ns2Var.a).d4.getLong(ny6.l(chat.id, "forumlasttopic"), 1L)));
                                    eVar.presentFragment(zw1Var2);
                                } else {
                                    eVar.presentFragment(new lic(bundle));
                                }
                                ns2Var.dismiss();
                                break;
                            }
                        } else {
                            ns2Var.m1.E(1);
                            ns2Var.F1.e();
                            break;
                        }
                    } else {
                        ns2Var.p1 = !ns2Var.p1;
                        ep7.s1(ns2Var.a).t5(ns2Var.n1, ns2Var.p1);
                        if (!(view instanceof e3c)) {
                            ns2Var.t1.d.k3.O(false);
                            break;
                        } else {
                            ((e3c) view).getCheckBox().c(ns2Var.p1, true);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
