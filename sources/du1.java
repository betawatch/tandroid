// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class du1 extends ul8 {
    public final /* synthetic */ db7 a;
    public final /* synthetic */ wu6 b;
    public final /* synthetic */ gw1 c;

    public du1(gw1 gw1Var, db7 db7Var, wu6 wu6Var) {
        this.c = gw1Var;
        this.a = db7Var;
        this.b = wu6Var;
    }

    @Override // ul8, am8
    public final void L(int i, bpc bpcVar, boolean z, int i2, int i3, boolean z2) {
        gw1 gw1Var = this.c;
        if (gw1Var.H5 != this.a) {
            return;
        }
        wu6 wu6Var = this.b;
        if (wu6Var.w || wu6Var.v || wu6Var.u || bpcVar != null) {
            gw1Var.I(wu6Var, bpcVar, z, i2, z2, 0L);
        } else {
            gw1Var.a0.v0();
        }
    }

    @Override // ul8, am8
    public final bm8 M(db7 db7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.b7(this.a, null, i, z, true);
    }

    @Override // ul8, am8
    public final boolean P() {
        gw1 gw1Var = this.c;
        if (gw1Var.a0 == null || !gw1Var.U7()) {
            return false;
        }
        gw1Var.a0.V();
        return true;
    }

    @Override // ul8, am8
    public final db7 V() {
        db7 db7Var = this.c.H5;
        db7 db7Var2 = this.a;
        if (db7Var == db7Var2) {
            return db7Var2;
        }
        return null;
    }

    @Override // ul8, am8
    public final void f(CharSequence charSequence) {
        this.c.a0.P1(charSequence, false);
    }

    @Override // ul8, am8
    public final boolean h() {
        return false;
    }
}
