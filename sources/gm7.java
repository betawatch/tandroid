// default package

import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class gm7 implements jk7 {
    public final float a;
    public final fm7 b;
    public final fm7 c;

    public gm7(float f, fm7 fm7Var, fm7 fm7Var2) {
        this.a = f;
        this.b = fm7Var;
        this.c = fm7Var2;
    }

    @Override // jk7
    public final mr4 a() {
        return null;
    }

    @Override // jk7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gm7)) {
            return false;
        }
        gm7 gm7Var = (gm7) obj;
        return Float.compare(this.a, gm7Var.a) == 0 && Objects.equals(this.b, gm7Var.b) && Objects.equals(this.c, gm7Var.c);
    }

    public final int hashCode() {
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        fm7 fm7Var = this.b;
        int hashCode = (floatToIntBits + (fm7Var != null ? fm7Var.hashCode() : 0)) * 31;
        fm7 fm7Var2 = this.c;
        return hashCode + (fm7Var2 != null ? fm7Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override // jk7
    public final void b(tx6 tx6Var) {
    }
}
