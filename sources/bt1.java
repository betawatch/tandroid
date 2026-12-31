// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class bt1 extends ei8 {
    public final /* synthetic */ z77 a;
    public final /* synthetic */ ds6 b;
    public final /* synthetic */ wu1 c;

    public bt1(wu1 wu1Var, z77 z77Var, ds6 ds6Var) {
        this.c = wu1Var;
        this.a = z77Var;
        this.b = ds6Var;
    }

    @Override // ei8, ki8
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        wu1 wu1Var = this.c;
        if (wu1Var.M5 != this.a) {
            return;
        }
        ds6 ds6Var = this.b;
        if (ds6Var.w || ds6Var.v || ds6Var.u || bmfVar != null) {
            wu1Var.L(ds6Var, bmfVar, z, i2, z2, 0L);
        } else {
            wu1Var.e0.w0();
        }
    }

    @Override // ei8, ki8
    public final li8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.m7(this.a, null, i, z, true);
    }

    @Override // ei8, ki8
    public final boolean P() {
        wu1 wu1Var = this.c;
        if (wu1Var.e0 == null || !wu1Var.g8()) {
            return false;
        }
        wu1Var.e0.W();
        return true;
    }

    @Override // ei8, ki8
    public final z77 V() {
        z77 z77Var = this.c.M5;
        z77 z77Var2 = this.a;
        if (z77Var == z77Var2) {
            return z77Var2;
        }
        return null;
    }

    @Override // ei8, ki8
    public final void f(CharSequence charSequence) {
        this.c.e0.X1(charSequence, false);
    }

    @Override // ei8, ki8
    public final boolean h() {
        return false;
    }
}
