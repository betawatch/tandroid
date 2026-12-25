// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rv1 extends ws8 {
    public final /* synthetic */ qh7 a;
    public final /* synthetic */ l17 b;
    public final /* synthetic */ wx1 c;

    public rv1(wx1 wx1Var, qh7 qh7Var, l17 l17Var) {
        this.c = wx1Var;
        this.a = qh7Var;
        this.b = l17Var;
    }

    @Override // ws8, ct8
    public final void L(int i, bzc bzcVar, boolean z, int i2, int i3, boolean z2) {
        wx1 wx1Var = this.c;
        if (wx1Var.L5 != this.a) {
            return;
        }
        l17 l17Var = this.b;
        if (l17Var.w || l17Var.v || l17Var.u || bzcVar != null) {
            wx1Var.L(l17Var, bzcVar, z, i2, z2, 0L);
        } else {
            wx1Var.e0.x0();
        }
    }

    @Override // ws8, ct8
    public final dt8 M(qh7 qh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.j7(this.a, null, i, z, true);
    }

    @Override // ws8, ct8
    public final boolean P() {
        wx1 wx1Var = this.c;
        if (wx1Var.e0 == null || !wx1Var.d8()) {
            return false;
        }
        wx1Var.e0.W();
        return true;
    }

    @Override // ws8, ct8
    public final qh7 V() {
        qh7 qh7Var = this.c.L5;
        qh7 qh7Var2 = this.a;
        if (qh7Var == qh7Var2) {
            return qh7Var2;
        }
        return null;
    }

    @Override // ws8, ct8
    public final void f(CharSequence charSequence) {
        this.c.e0.W1(charSequence, false);
    }

    @Override // ws8, ct8
    public final boolean h() {
        return false;
    }
}
