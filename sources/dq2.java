// default package

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dq2 implements dkc, ux7, ekc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oq2 b;

    public /* synthetic */ dq2(oq2 oq2Var, byte b) {
        this.a = b;
        this.b = oq2Var;
    }

    @Override // ux7
    public final tad A0(View view, tad tadVar) {
        qad qadVar = tadVar.a;
        nu5 f = qadVar.f(527);
        oq2 oq2Var = this.b;
        oq2Var.J1 = f;
        oq2Var.K1 = qadVar.f(519);
        oq2Var.v1.j(pl.M(56.0f) + oq2Var.J1.b, oq2Var.J1.d, false);
        oq2Var.x1.invalidate();
        return tad.b;
    }

    @Override // ekc
    public final Boolean e(rfc rfcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        int i = oq2.L1;
        Object obj = rfcVar.H;
        boolean z4 = obj instanceof TLRPC.Chat;
        oq2 oq2Var = this.b;
        boolean z5 = true;
        if (!z4) {
            if (obj instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) obj;
                long j2 = user.id;
                boolean v = bjc.v(user);
                TLRPC.Chat chat = oq2Var.l1;
                z = chat != null && ((user.bot && user.bot_can_edit) || ne2.y(27, chat));
                j = j2;
                z2 = v;
                z3 = false;
            }
            z5 = false;
            return Boolean.valueOf(z5);
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) obj;
        long j3 = -chat2.id;
        boolean V = ne2.V(chat2);
        TLRPC.Chat chat3 = oq2Var.l1;
        z = chat3 != null && (chat2.creator || ne2.y(27, chat3));
        j = j3;
        z3 = V;
        z2 = false;
        if (z) {
            ny5 I = ny5.I(oq2Var.c, null, view);
            I.b(R.drawable.msg_cancel, ag6.M0(2131751872, null), new dn1(oq2Var, z2, z3, j, (byte) 2), true);
            I.Z(oq2Var.q1.d.Z0(view, true));
            I.c0();
            return Boolean.valueOf(z5);
        }
        z5 = false;
        return Boolean.valueOf(z5);
    }

    @Override // dkc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        long j;
        TLRPC.Chat chat;
        byte b = this.a;
        oq2 oq2Var = this.b;
        rfc rfcVar = (rfc) obj;
        View view = (View) obj2;
        switch (b) {
            case 0:
                oq2Var.B0(rfcVar);
                break;
            case 1:
            default:
                int i = oq2.L1;
                oq2Var.y0(rfcVar);
                break;
            case 2:
                int i2 = oq2.L1;
                oq2Var.B0(rfcVar);
                break;
            case 3:
                int i3 = oq2.L1;
                e eVar = oq2Var.p1;
                if (!oq2Var.y0(rfcVar)) {
                    int i4 = rfcVar.d;
                    boolean z = false;
                    if (i4 != 101) {
                        if (i4 != 100) {
                            Object obj3 = rfcVar.H;
                            if (obj3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                                z = ne2.V(chat2);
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
                                        zt2.u(null, z ? 2131751887 : 2131751884, new c41((FrameLayout) oq2Var.b, oq2Var.H0), R.raw.e_hand_2, 36);
                                        break;
                                    }
                                } else {
                                    q06 q06Var = new q06(oq2Var.getContext(), chat, null, oq2Var.p1, oq2Var.H0);
                                    q06Var.o1 = new c41((FrameLayout) oq2Var.b, oq2Var.H0);
                                    q06Var.show();
                                    break;
                                }
                            } else {
                                if (eVar instanceof bw1) {
                                    bw1 bw1Var = (bw1) eVar;
                                    TLRPC.Chat chat3 = bw1Var.e;
                                    TLRPC.User h = bw1Var.h();
                                    if ((chat3 != null && chat3.id == (-j)) || (h != null && h.id == j)) {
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
                                if (!ne2.c0(chat)) {
                                    eVar.presentFragment(new bw1(bundle));
                                } else if (ne2.a(chat)) {
                                    bw1 bw1Var2 = new bw1(bundle);
                                    tr4.a(bw1Var2, zj7.a(j, kh7.s1(oq2Var.a).a4.getLong(wx6.n(chat.id, "forumlasttopic"), 1L)));
                                    eVar.presentFragment(bw1Var2);
                                } else {
                                    eVar.presentFragment(new f7c(bundle));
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
                        kh7.s1(oq2Var.a).t5(oq2Var.k1, oq2Var.m1);
                        if (!(view instanceof gsb)) {
                            oq2Var.q1.d.g3.O(false);
                            break;
                        } else {
                            ((gsb) view).getCheckBox().c(oq2Var.m1, true);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
