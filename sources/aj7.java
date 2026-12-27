// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class aj7 implements vk9 {
    public final /* synthetic */ e a;
    public final /* synthetic */ hj7 b;

    public aj7(hj7 hj7Var, e eVar) {
        this.b = hj7Var;
        this.a = eVar;
    }

    @Override // vk9
    public final boolean E0() {
        return false;
    }

    @Override // vk9
    public final boolean S() {
        return false;
    }

    @Override // vk9
    public final void o(View view, kl9 kl9Var, boolean z, boolean z2) {
        byte b;
        long j;
        boolean z3;
        e eVar;
        boolean z4;
        kl9 kl9Var2 = kl9Var;
        if (kl9Var2 != null) {
            hj7 hj7Var = this.b;
            zi7 zi7Var = hj7Var.h0;
            xi7 xi7Var = hj7Var.d0;
            int i = hj7Var.c;
            if (zi7Var != null) {
                boolean z5 = !aee.h(i).p() && kl9Var2.d;
                vf2 vf2Var = hj7Var.T;
                if (vf2Var != null) {
                    hh7 messageObject = vf2Var.getMessageObject();
                    if (messageObject == null) {
                        return;
                    }
                    TLRPC.Message message = messageObject.k;
                    long j2 = message.effect;
                    long j3 = kl9Var2.c;
                    b = 4;
                    int i2 = message.flags2;
                    if (j3 == j2) {
                        message.flags2 = i2 & (-5);
                        message.effect = 0L;
                        z4 = true;
                    } else {
                        message.flags2 = i2 | 4;
                        message.effect = j3;
                        z4 = false;
                    }
                    if (!z5) {
                        hj7Var.T.M3(messageObject, hj7Var.j(messageObject), hj7Var.Q.size() > 1, false, false);
                        hj7Var.h0.setSelectedReactionAnimated(z4 ? null : kl9Var2);
                        if (hj7Var.h0.getReactionsWindow() != null && hj7Var.h0.getReactionsWindow().m != null) {
                            s93 s93Var = hj7Var.h0.getReactionsWindow().m;
                            if (z4) {
                                kl9Var2 = null;
                            }
                            s93Var.setSelectedReaction(kl9Var2);
                            hj7Var.h0.getReactionsWindow().a.invalidate();
                        }
                    }
                    xi7Var.c();
                    if (!z4) {
                        xi7Var.n(hj7Var.T, 0, false, false);
                    }
                    if (z5) {
                        TLRPC.Message message2 = messageObject.k;
                        message2.effect = j2;
                        if (j2 == 0) {
                            message2.flags2 &= -5;
                        }
                    }
                    yi7 yi7Var = hj7Var.a0;
                    if (yi7Var != null) {
                        yi7Var.setEffect(messageObject.k.effect);
                    }
                    hj7Var.m(messageObject.k.effect);
                } else {
                    b = 4;
                    if (hj7Var.o0 != null) {
                        long j4 = kl9Var2.c;
                        if (j4 == hj7Var.L) {
                            hj7Var.L = 0L;
                            z3 = true;
                            j = 0;
                        } else {
                            hj7Var.L = j4;
                            j = j4;
                            z3 = false;
                        }
                        yi7 yi7Var2 = hj7Var.a0;
                        if (yi7Var2 != null) {
                            yi7Var2.setEffect(j);
                        }
                        hj7Var.m(hj7Var.L);
                        if (!z5) {
                            TLRPC.TL_availableEffect b1 = hj7Var.L == 0 ? null : wp7.w1(i).b1(hj7Var.L);
                            nn nnVar = hj7Var.M;
                            if (nnVar != null) {
                                if (hj7Var.L == 0 || b1 == null) {
                                    nnVar.g(null, true);
                                } else {
                                    nnVar.g(o24.g(b1.emoticon), true);
                                }
                            }
                            hj7Var.h0.setSelectedReactionAnimated(z3 ? null : kl9Var2);
                            if (hj7Var.h0.getReactionsWindow() != null && hj7Var.h0.getReactionsWindow().m != null) {
                                s93 s93Var2 = hj7Var.h0.getReactionsWindow().m;
                                if (z3) {
                                    kl9Var2 = null;
                                }
                                s93Var2.setSelectedReaction(kl9Var2);
                                hj7Var.h0.getReactionsWindow().a.invalidate();
                            }
                        }
                        xi7Var.c();
                        if (!z3) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            long j5 = hj7Var.L;
                            tL_message.effect = j5;
                            if (j5 != 0) {
                                tL_message.flags2 |= 4;
                            }
                            hj7Var.d0.d(null, 0, null, new hh7(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                        }
                    }
                }
                if (z5 && (eVar = this.a) != null) {
                    new w51(hj7Var.J, hj7Var.b).Q(R.raw.star_premium_2, 36, an.S2(oo6.M0(2131754206, null), -1, 2, new qi0(eVar, b), null)).j();
                }
                hj7Var.K.invalidate();
            }
        }
    }

    @Override // vk9
    public final boolean v() {
        return true;
    }

    @Override // vk9
    public final void w0() {
    }

    @Override // vk9
    public final void r0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
