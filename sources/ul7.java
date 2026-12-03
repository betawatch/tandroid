// default package

import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ul7 implements xj7 {
    public final float a;
    public final tl7 b;
    public final tl7 c;

    public ul7(float f, tl7 tl7Var, tl7 tl7Var2) {
        this.a = f;
        this.b = tl7Var;
        this.c = tl7Var2;
    }

    @Override // xj7
    public final cr4 a() {
        return null;
    }

    @Override // xj7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ul7)) {
            return false;
        }
        ul7 ul7Var = (ul7) obj;
        return Float.compare(this.a, ul7Var.a) == 0 && Objects.equals(this.b, ul7Var.b) && Objects.equals(this.c, ul7Var.c);
    }

    public final int hashCode() {
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        tl7 tl7Var = this.b;
        int hashCode = (floatToIntBits + (tl7Var != null ? tl7Var.hashCode() : 0)) * 31;
        tl7 tl7Var2 = this.c;
        return hashCode + (tl7Var2 != null ? tl7Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override // xj7
    public final void b(hx6 hx6Var) {
    }
}
