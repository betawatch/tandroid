// default package

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mq2 implements elc, gz7, flc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xq2 b;

    public /* synthetic */ mq2(xq2 xq2Var, byte b) {
        this.a = b;
        this.b = xq2Var;
    }

    @Override // gz7
    public final sbd f0(View view, sbd sbdVar) {
        pbd pbdVar = sbdVar.a;
        yv5 f = pbdVar.f(527);
        xq2 xq2Var = this.b;
        xq2Var.J1 = f;
        xq2Var.K1 = pbdVar.f(519);
        xq2Var.v1.j(bm.M(56.0f) + xq2Var.J1.b, xq2Var.J1.d, false);
        xq2Var.x1.invalidate();
        return sbd.b;
    }

    @Override // elc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        long j;
        TLRPC.Chat chat;
        byte b = this.a;
        xq2 xq2Var = this.b;
        sgc sgcVar = (sgc) obj;
        View view = (View) obj2;
        switch (b) {
            case 0:
                xq2Var.B0(sgcVar);
                break;
            case 1:
            default:
                int i = xq2.L1;
                xq2Var.y0(sgcVar);
                break;
            case 2:
                int i2 = xq2.L1;
                xq2Var.B0(sgcVar);
                break;
            case 3:
                int i3 = xq2.L1;
                e eVar = xq2Var.p1;
                if (!xq2Var.y0(sgcVar)) {
                    int i4 = sgcVar.d;
                    boolean z = false;
                    if (i4 != 101) {
                        if (i4 != 100) {
                            Object obj3 = sgcVar.H;
                            if (obj3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                                z = we2.V(chat2);
                                j = -chat2.id;
                                chat = chat2;
                            } else if (obj3 instanceof TLRPC.User) {
                                j = ((TLRPC.User) obj3).id;
                                chat = null;
                            }
                            int b2 = gr2.b(xq2Var.a, j);
                            if (b2 != 1 && b2 != 2) {
                                if (b2 != 3) {
                                    if (b2 == 4) {
                                        lu2.u(null, z ? 2131751888 : 2131751885, new m41((FrameLayout) xq2Var.b, xq2Var.H0), R.raw.e_hand_2, 36);
                                        break;
                                    }
                                } else {
                                    z16 z16Var = new z16(xq2Var.getContext(), chat, null, xq2Var.p1, xq2Var.H0);
                                    z16Var.o1 = new m41((FrameLayout) xq2Var.b, xq2Var.H0);
                                    z16Var.show();
                                    break;
                                }
                            } else {
                                if (eVar instanceof kw1) {
                                    kw1 kw1Var = (kw1) eVar;
                                    TLRPC.Chat chat3 = kw1Var.e;
                                    TLRPC.User i5 = kw1Var.i();
                                    if ((chat3 != null && chat3.id == (-j)) || (i5 != null && i5.id == j)) {
                                        xq2Var.dismiss();
                                        break;
                                    }
                                }
                                Bundle bundle = new Bundle();
                                if (j > 0) {
                                    bundle.putLong("user_id", j);
                                } else {
                                    bundle.putLong("chat_id", -j);
                                }
                                if (!we2.c0(chat)) {
                                    eVar.presentFragment(new kw1(bundle));
                                } else if (we2.a(chat)) {
                                    kw1 kw1Var2 = new kw1(bundle);
                                    bs4.a(kw1Var2, ll7.a(j, xi7.s1(xq2Var.a).a4.getLong(j07.n(chat.id, "forumlasttopic"), 1L)));
                                    eVar.presentFragment(kw1Var2);
                                } else {
                                    eVar.presentFragment(new f8c(bundle));
                                }
                                xq2Var.dismiss();
                                break;
                            }
                        } else {
                            xq2Var.j1.E(1);
                            xq2Var.C1.e();
                            break;
                        }
                    } else {
                        xq2Var.m1 = !xq2Var.m1;
                        xi7.s1(xq2Var.a).t5(xq2Var.k1, xq2Var.m1);
                        if (!(view instanceof jtb)) {
                            xq2Var.q1.d.h3.O(false);
                            break;
                        } else {
                            ((jtb) view).getCheckBox().c(xq2Var.m1, true);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // flc
    public final Boolean j(sgc sgcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        int i = xq2.L1;
        Object obj = sgcVar.H;
        boolean z4 = obj instanceof TLRPC.Chat;
        xq2 xq2Var = this.b;
        boolean z5 = true;
        if (!z4) {
            if (obj instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) obj;
                long j2 = user.id;
                boolean v = bkc.v(user);
                TLRPC.Chat chat = xq2Var.l1;
                z = chat != null && ((user.bot && user.bot_can_edit) || we2.y(27, chat));
                j = j2;
                z2 = v;
                z3 = false;
            }
            z5 = false;
            return Boolean.valueOf(z5);
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) obj;
        long j3 = -chat2.id;
        boolean V = we2.V(chat2);
        TLRPC.Chat chat3 = xq2Var.l1;
        z = chat3 != null && (chat2.creator || we2.y(27, chat3));
        j = j3;
        z3 = V;
        z2 = false;
        if (z) {
            wz5 I = wz5.I(xq2Var.c, null, view);
            I.b(R.drawable.msg_cancel, kh6.M0(2131751873, null), new on1(xq2Var, z2, z3, j, (byte) 2), true);
            I.Z(xq2Var.q1.d.a1(view, true));
            I.c0();
            return Boolean.valueOf(z5);
        }
        z5 = false;
        return Boolean.valueOf(z5);
    }
}
