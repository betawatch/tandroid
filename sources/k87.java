// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class k87 implements w69 {
    public final /* synthetic */ e a;
    public final /* synthetic */ r87 b;

    public k87(r87 r87Var, e eVar) {
        this.b = r87Var;
        this.a = eVar;
    }

    @Override // w69
    public final void a(View view, l79 l79Var, boolean z, boolean z2) {
        long j;
        boolean z3;
        e eVar;
        boolean z4;
        long j2;
        l79 l79Var2 = l79Var;
        if (l79Var2 != null) {
            r87 r87Var = this.b;
            j87 j87Var = r87Var.e0;
            h87 h87Var = r87Var.a0;
            int i = r87Var.c;
            if (j87Var != null) {
                boolean z5 = !aec.h(i).p() && l79Var2.d;
                bd2 bd2Var = r87Var.Q;
                if (bd2Var != null) {
                    s67 messageObject = bd2Var.getMessageObject();
                    if (messageObject == null) {
                        return;
                    }
                    TLRPC.Message message = messageObject.k;
                    long j3 = message.effect;
                    long j4 = l79Var2.c;
                    int i2 = message.flags2;
                    if (j4 == j3) {
                        message.flags2 = i2 & (-5);
                        message.effect = 0L;
                        z4 = true;
                    } else {
                        message.flags2 = i2 | 4;
                        message.effect = j4;
                        z4 = false;
                    }
                    if (z5) {
                        j2 = j3;
                    } else {
                        j2 = j3;
                        r87Var.Q.z3(messageObject, r87Var.j(messageObject), r87Var.N.size() > 1, false, false, false);
                        r87Var.e0.setSelectedReactionAnimated(z4 ? null : l79Var2);
                        if (r87Var.e0.getReactionsWindow() != null && r87Var.e0.getReactionsWindow().m != null) {
                            h63 h63Var = r87Var.e0.getReactionsWindow().m;
                            if (z4) {
                                l79Var2 = null;
                            }
                            h63Var.setSelectedReaction(l79Var2);
                            r87Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    h87Var.c();
                    if (!z4) {
                        h87Var.n(r87Var.Q, 0, false, false);
                    }
                    if (z5) {
                        TLRPC.Message message2 = messageObject.k;
                        message2.effect = j2;
                        if (j2 == 0) {
                            message2.flags2 &= -5;
                        }
                    }
                    i87 i87Var = r87Var.X;
                    if (i87Var != null) {
                        i87Var.setEffect(messageObject.k.effect);
                    }
                    r87Var.m(messageObject.k.effect);
                } else if (r87Var.l0 != null) {
                    long j5 = l79Var2.c;
                    if (j5 == r87Var.I) {
                        r87Var.I = 0L;
                        z3 = true;
                        j = 0;
                    } else {
                        r87Var.I = j5;
                        j = j5;
                        z3 = false;
                    }
                    i87 i87Var2 = r87Var.X;
                    if (i87Var2 != null) {
                        i87Var2.setEffect(j);
                    }
                    r87Var.m(r87Var.I);
                    if (!z5) {
                        TLRPC.TL_availableEffect a1 = r87Var.I == 0 ? null : ye7.t1(i).a1(r87Var.I);
                        um umVar = r87Var.J;
                        if (umVar != null) {
                            if (r87Var.I == 0 || a1 == null) {
                                umVar.g(null, true);
                            } else {
                                umVar.g(uw3.g(a1.emoticon), true);
                            }
                        }
                        r87Var.e0.setSelectedReactionAnimated(z3 ? null : l79Var2);
                        if (r87Var.e0.getReactionsWindow() != null && r87Var.e0.getReactionsWindow().m != null) {
                            h63 h63Var2 = r87Var.e0.getReactionsWindow().m;
                            if (z3) {
                                l79Var2 = null;
                            }
                            h63Var2.setSelectedReaction(l79Var2);
                            r87Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    h87Var.c();
                    if (!z3) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        long j6 = r87Var.I;
                        tL_message.effect = j6;
                        if (j6 != 0) {
                            tL_message.flags2 |= 4;
                        }
                        r87Var.a0.d(null, 0, null, new s67(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                    }
                }
                if (z5 && (eVar = this.a) != null) {
                    new d41(r87Var.G, r87Var.b).Q(R.raw.star_premium_2, 36, hm.N2(nd6.M0(2131754214, null), -1, 2, new bx1(eVar, (byte) 3), null)).j();
                }
                r87Var.H.invalidate();
            }
        }
    }

    @Override // w69
    public final boolean b() {
        return true;
    }

    @Override // w69
    public final boolean c() {
        return false;
    }

    @Override // w69
    public final boolean n() {
        return false;
    }

    @Override // w69
    public final void m() {
    }

    @Override // w69
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
