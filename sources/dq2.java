// default package

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dq2 implements oic, lw7, pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oq2 b;

    public /* synthetic */ dq2(oq2 oq2Var, byte b) {
        this.a = b;
        this.b = oq2Var;
    }

    @Override // pic
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        int i = oq2.L1;
        Object obj = cecVar.H;
        boolean z4 = obj instanceof TLRPC.Chat;
        oq2 oq2Var = this.b;
        boolean z5 = true;
        if (!z4) {
            if (obj instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) obj;
                long j2 = user.id;
                boolean v = mhc.v(user);
                TLRPC.Chat chat = oq2Var.l1;
                z = chat != null && ((user.bot && user.bot_can_edit) || oe2.y(27, chat));
                j = j2;
                z2 = v;
                z3 = false;
            }
            z5 = false;
            return Boolean.valueOf(z5);
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) obj;
        long j3 = -chat2.id;
        boolean V = oe2.V(chat2);
        TLRPC.Chat chat3 = oq2Var.l1;
        z = chat3 != null && (chat2.creator || oe2.y(27, chat3));
        j = j3;
        z3 = V;
        z2 = false;
        if (z) {
            dy5 I = dy5.I(oq2Var.c, null, view);
            I.b(R.drawable.msg_cancel, qf6.M0(2131751872, null), new en1(oq2Var, z2, z3, j, (byte) 2), true);
            I.Z(oq2Var.q1.d.Z0(view, true));
            I.c0();
            return Boolean.valueOf(z5);
        }
        z5 = false;
        return Boolean.valueOf(z5);
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        long j;
        TLRPC.Chat chat;
        byte b = this.a;
        oq2 oq2Var = this.b;
        cec cecVar = (cec) obj;
        View view = (View) obj2;
        switch (b) {
            case 0:
                oq2Var.B0(cecVar);
                break;
            case 1:
            default:
                int i = oq2.L1;
                oq2Var.y0(cecVar);
                break;
            case 2:
                int i2 = oq2.L1;
                oq2Var.B0(cecVar);
                break;
            case 3:
                int i3 = oq2.L1;
                e eVar = oq2Var.p1;
                if (!oq2Var.y0(cecVar)) {
                    int i4 = cecVar.d;
                    boolean z = false;
                    if (i4 != 101) {
                        if (i4 != 100) {
                            Object obj3 = cecVar.H;
                            if (obj3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                                z = oe2.V(chat2);
                                j = -chat2.id;
                                chat = chat2;
                            } else if (obj3 instanceof TLRPC.User) {
                                j = ((TLRPC.User) obj3).id;
                                chat = null;
                            }
                            int b2 = xq2.b(oq2Var.a, j);
                            if (b2 != 1 && b2 != 2) {
                                if (b2 != 3) {
                                    if (b2 == 4) {
                                        zt2.v(null, z ? 2131751887 : 2131751884, new c41((FrameLayout) oq2Var.b, oq2Var.H0), R.raw.e_hand_2, 36);
                                        break;
                                    }
                                } else {
                                    h06 h06Var = new h06(oq2Var.getContext(), chat, null, oq2Var.p1, oq2Var.H0);
                                    h06Var.o1 = new c41((FrameLayout) oq2Var.b, oq2Var.H0);
                                    h06Var.show();
                                    break;
                                }
                            } else {
                                if (eVar instanceof cw1) {
                                    cw1 cw1Var = (cw1) eVar;
                                    TLRPC.Chat chat3 = cw1Var.e;
                                    TLRPC.User i5 = cw1Var.i();
                                    if ((chat3 != null && chat3.id == (-j)) || (i5 != null && i5.id == j)) {
                                        oq2Var.dismiss();
                                        break;
                                    }
                                }
                                Bundle bundle = new Bundle();
                                if (j > 0) {
                                    bundle.putLong("user_id", j);
                                } else {
                                    bundle.putLong("chat_id", -j);
                                }
                                if (!oe2.c0(chat)) {
                                    eVar.presentFragment(new cw1(bundle));
                                } else if (oe2.a(chat)) {
                                    cw1 cw1Var2 = new cw1(bundle);
                                    lr4.a(cw1Var2, oj7.a(j, ah7.s1(oq2Var.a).a4.getLong(x07.n(chat.id, "forumlasttopic"), 1L)));
                                    eVar.presentFragment(cw1Var2);
                                } else {
                                    eVar.presentFragment(new r5c(bundle));
                                }
                                oq2Var.dismiss();
                                break;
                            }
                        } else {
                            oq2Var.j1.D(1);
                            oq2Var.C1.e();
                            break;
                        }
                    } else {
                        oq2Var.m1 = !oq2Var.m1;
                        ah7.s1(oq2Var.a).t5(oq2Var.k1, oq2Var.m1);
                        if (!(view instanceof tqb)) {
                            oq2Var.q1.d.g3.O(false);
                            break;
                        } else {
                            ((tqb) view).getCheckBox().c(oq2Var.m1, true);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // lw7
    public final d9d p0(View view, d9d d9dVar) {
        a9d a9dVar = d9dVar.a;
        gu5 f = a9dVar.f(527);
        oq2 oq2Var = this.b;
        oq2Var.J1 = f;
        oq2Var.K1 = a9dVar.f(519);
        oq2Var.v1.j(pl.M(56.0f) + oq2Var.J1.b, oq2Var.J1.d, false);
        oq2Var.x1.invalidate();
        return d9d.b;
    }
}
