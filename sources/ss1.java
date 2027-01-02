// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ss1 extends kf8 {
    public final /* synthetic */ n57 a;
    public final /* synthetic */ vp6 b;
    public final /* synthetic */ ku1 c;

    public ss1(ku1 ku1Var, n57 n57Var, vp6 vp6Var) {
        this.c = ku1Var;
        this.a = n57Var;
        this.b = vp6Var;
    }

    @Override // kf8, qf8
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        ku1 ku1Var = this.c;
        if (ku1Var.M5 != this.a) {
            return;
        }
        vp6 vp6Var = this.b;
        if (vp6Var.w || vp6Var.v || vp6Var.u || bmfVar != null) {
            ku1Var.L(vp6Var, bmfVar, z, i2, z2, 0L);
        } else {
            ku1Var.e0.x0();
        }
    }

    @Override // kf8, qf8
    public final rf8 M(n57 n57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.m7(this.a, null, i, z, true);
    }

    @Override // kf8, qf8
    public final boolean P() {
        ku1 ku1Var = this.c;
        if (ku1Var.e0 == null || !ku1Var.g8()) {
            return false;
        }
        ku1Var.e0.W();
        return true;
    }

    @Override // kf8, qf8
    public final n57 V() {
        n57 n57Var = this.c.M5;
        n57 n57Var2 = this.a;
        if (n57Var == n57Var2) {
            return n57Var2;
        }
        return null;
    }

    @Override // kf8, qf8
    public final void f(CharSequence charSequence) {
        this.c.e0.X1(charSequence, false);
    }

    @Override // kf8, qf8
    public final boolean h() {
        return false;
    }
}
