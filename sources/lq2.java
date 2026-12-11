// default package

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lq2 implements vkc, ty7, wkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wq2 b;

    public /* synthetic */ lq2(wq2 wq2Var, byte b) {
        this.a = b;
        this.b = wq2Var;
    }

    @Override // ty7
    public final kbd F0(View view, kbd kbdVar) {
        hbd hbdVar = kbdVar.a;
        xv5 f = hbdVar.f(527);
        wq2 wq2Var = this.b;
        wq2Var.J1 = f;
        wq2Var.K1 = hbdVar.f(519);
        wq2Var.v1.j(am.M(56.0f) + wq2Var.J1.b, wq2Var.J1.d, false);
        wq2Var.x1.invalidate();
        return kbd.b;
    }

    @Override // wkc
    public final Boolean h(ggc ggcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        int i = wq2.L1;
        Object obj = ggcVar.H;
        boolean z4 = obj instanceof TLRPC.Chat;
        wq2 wq2Var = this.b;
        boolean z5 = true;
        if (!z4) {
            if (obj instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) obj;
                long j2 = user.id;
                boolean v = rjc.v(user);
                TLRPC.Chat chat = wq2Var.l1;
                z = chat != null && ((user.bot && user.bot_can_edit) || ve2.y(27, chat));
                j = j2;
                z2 = v;
                z3 = false;
            }
            z5 = false;
            return Boolean.valueOf(z5);
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) obj;
        long j3 = -chat2.id;
        boolean V = ve2.V(chat2);
        TLRPC.Chat chat3 = wq2Var.l1;
        z = chat3 != null && (chat2.creator || ve2.y(27, chat3));
        j = j3;
        z3 = V;
        z2 = false;
        if (z) {
            uz5 I = uz5.I(wq2Var.c, null, view);
            I.b(R.drawable.msg_cancel, jh6.M0(2131751874, null), new ln1(wq2Var, z2, z3, j, (byte) 2), true);
            I.Z(wq2Var.q1.d.a1(view, true));
            I.c0();
            return Boolean.valueOf(z5);
        }
        z5 = false;
        return Boolean.valueOf(z5);
    }

    @Override // vkc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        long j;
        TLRPC.Chat chat;
        byte b = this.a;
        wq2 wq2Var = this.b;
        ggc ggcVar = (ggc) obj;
        View view = (View) obj2;
        switch (b) {
            case 0:
                wq2Var.B0(ggcVar);
                break;
            case 1:
            default:
                int i = wq2.L1;
                wq2Var.y0(ggcVar);
                break;
            case 2:
                int i2 = wq2.L1;
                wq2Var.B0(ggcVar);
                break;
            case 3:
                int i3 = wq2.L1;
                e eVar = wq2Var.p1;
                if (!wq2Var.y0(ggcVar)) {
                    int i4 = ggcVar.d;
                    boolean z = false;
                    if (i4 != 101) {
                        if (i4 != 100) {
                            Object obj3 = ggcVar.H;
                            if (obj3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                                z = ve2.V(chat2);
                                j = -chat2.id;
                                chat = chat2;
                            } else if (obj3 instanceof TLRPC.User) {
                                j = ((TLRPC.User) obj3).id;
                                chat = null;
                            }
                            int b2 = fr2.b(wq2Var.a, j);
                            if (b2 != 1 && b2 != 2) {
                                if (b2 != 3) {
                                    if (b2 == 4) {
                                        ku2.u(null, z ? 2131751889 : 2131751886, new m41((FrameLayout) wq2Var.b, wq2Var.H0), R.raw.e_hand_2, 36);
                                        break;
                                    }
                                } else {
                                    x16 x16Var = new x16(wq2Var.getContext(), chat, null, wq2Var.p1, wq2Var.H0);
                                    x16Var.o1 = new m41((FrameLayout) wq2Var.b, wq2Var.H0);
                                    x16Var.show();
                                    break;
                                }
                            } else {
                                if (eVar instanceof hw1) {
                                    hw1 hw1Var = (hw1) eVar;
                                    TLRPC.Chat chat3 = hw1Var.e;
                                    TLRPC.User i5 = hw1Var.i();
                                    if ((chat3 != null && chat3.id == (-j)) || (i5 != null && i5.id == j)) {
                                        wq2Var.dismiss();
                                        break;
                                    }
                                }
                                Bundle bundle = new Bundle();
                                if (j > 0) {
                                    bundle.putLong("user_id", j);
                                } else {
                                    bundle.putLong("chat_id", -j);
                                }
                                if (!ve2.c0(chat)) {
                                    eVar.presentFragment(new hw1(bundle));
                                } else if (ve2.a(chat)) {
                                    hw1 hw1Var2 = new hw1(bundle);
                                    zr4.a(hw1Var2, yk7.a(j, li7.s1(wq2Var.a).a4.getLong(xz6.n(chat.id, "forumlasttopic"), 1L)));
                                    eVar.presentFragment(hw1Var2);
                                } else {
                                    eVar.presentFragment(new z7c(bundle));
                                }
                                wq2Var.dismiss();
                                break;
                            }
                        } else {
                            wq2Var.j1.C(1);
                            wq2Var.C1.e();
                            break;
                        }
                    } else {
                        wq2Var.m1 = !wq2Var.m1;
                        li7.s1(wq2Var.a).t5(wq2Var.k1, wq2Var.m1);
                        if (!(view instanceof etb)) {
                            wq2Var.q1.d.h3.O(false);
                            break;
                        } else {
                            ((etb) view).getCheckBox().c(wq2Var.m1, true);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
