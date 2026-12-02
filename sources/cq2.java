// default package

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cq2 implements oic, lw7, pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nq2 b;

    public /* synthetic */ cq2(nq2 nq2Var, byte b) {
        this.a = b;
        this.b = nq2Var;
    }

    @Override // pic
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        int i = nq2.L1;
        Object obj = cecVar.H;
        boolean z4 = obj instanceof TLRPC.Chat;
        nq2 nq2Var = this.b;
        boolean z5 = true;
        if (!z4) {
            if (obj instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) obj;
                long j2 = user.id;
                boolean v = mhc.v(user);
                TLRPC.Chat chat = nq2Var.l1;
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
        TLRPC.Chat chat3 = nq2Var.l1;
        z = chat3 != null && (chat2.creator || ne2.y(27, chat3));
        j = j3;
        z3 = V;
        z2 = false;
        if (z) {
            cy5 I = cy5.I(nq2Var.c, null, view);
            I.b(R.drawable.msg_cancel, pf6.M0(2131751872, null), new dn1(nq2Var, z2, z3, j, (byte) 2), true);
            I.Z(nq2Var.q1.d.Z0(view, true));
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
        nq2 nq2Var = this.b;
        cec cecVar = (cec) obj;
        View view = (View) obj2;
        switch (b) {
            case 0:
                nq2Var.B0(cecVar);
                break;
            case 1:
            default:
                int i = nq2.L1;
                nq2Var.y0(cecVar);
                break;
            case 2:
                int i2 = nq2.L1;
                nq2Var.B0(cecVar);
                break;
            case 3:
                int i3 = nq2.L1;
                e eVar = nq2Var.p1;
                if (!nq2Var.y0(cecVar)) {
                    int i4 = cecVar.d;
                    boolean z = false;
                    if (i4 != 101) {
                        if (i4 != 100) {
                            Object obj3 = cecVar.H;
                            if (obj3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                                z = ne2.V(chat2);
                                j = -chat2.id;
                                chat = chat2;
                            } else if (obj3 instanceof TLRPC.User) {
                                j = ((TLRPC.User) obj3).id;
                                chat = null;
                            }
                            int b2 = wq2.b(nq2Var.a, j);
                            if (b2 != 1 && b2 != 2) {
                                if (b2 != 3) {
                                    if (b2 == 4) {
                                        wt2.v(null, z ? 2131751887 : 2131751884, new b41((FrameLayout) nq2Var.b, nq2Var.H0), R.raw.e_hand_2, 36);
                                        break;
                                    }
                                } else {
                                    g06 g06Var = new g06(nq2Var.getContext(), chat, null, nq2Var.p1, nq2Var.H0);
                                    g06Var.o1 = new b41((FrameLayout) nq2Var.b, nq2Var.H0);
                                    g06Var.show();
                                    break;
                                }
                            } else {
                                if (eVar instanceof bw1) {
                                    bw1 bw1Var = (bw1) eVar;
                                    TLRPC.Chat chat3 = bw1Var.e;
                                    TLRPC.User i5 = bw1Var.i();
                                    if ((chat3 != null && chat3.id == (-j)) || (i5 != null && i5.id == j)) {
                                        nq2Var.dismiss();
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
                                    kr4.a(bw1Var2, oj7.a(j, zg7.s1(nq2Var.a).Y3.getLong(ny6.n(chat.id, "forumlasttopic"), 1L)));
                                    eVar.presentFragment(bw1Var2);
                                } else {
                                    eVar.presentFragment(new r5c(bundle));
                                }
                                nq2Var.dismiss();
                                break;
                            }
                        } else {
                            nq2Var.j1.D(1);
                            nq2Var.C1.e();
                            break;
                        }
                    } else {
                        nq2Var.m1 = !nq2Var.m1;
                        zg7.s1(nq2Var.a).r5(nq2Var.k1, nq2Var.m1);
                        if (!(view instanceof tqb)) {
                            nq2Var.q1.d.g3.O(false);
                            break;
                        } else {
                            ((tqb) view).getCheckBox().c(nq2Var.m1, true);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // lw7
    public final e9d p0(View view, e9d e9dVar) {
        b9d b9dVar = e9dVar.a;
        fu5 f = b9dVar.f(527);
        nq2 nq2Var = this.b;
        nq2Var.J1 = f;
        nq2Var.K1 = b9dVar.f(519);
        nq2Var.v1.j(ol.M(56.0f) + nq2Var.J1.b, nq2Var.J1.d, false);
        nq2Var.x1.invalidate();
        return e9d.b;
    }
}
