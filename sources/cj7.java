// default package

import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class cj7 implements ah7 {
    public final float a;
    public final bj7 b;
    public final bj7 c;

    public cj7(float f, bj7 bj7Var, bj7 bj7Var2) {
        this.a = f;
        this.b = bj7Var;
        this.c = bj7Var2;
    }

    @Override // ah7
    public final ip4 a() {
        return null;
    }

    @Override // ah7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cj7)) {
            return false;
        }
        cj7 cj7Var = (cj7) obj;
        return Float.compare(this.a, cj7Var.a) == 0 && Objects.equals(this.b, cj7Var.b) && Objects.equals(this.c, cj7Var.c);
    }

    public final int hashCode() {
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        bj7 bj7Var = this.b;
        int hashCode = (floatToIntBits + (bj7Var != null ? bj7Var.hashCode() : 0)) * 31;
        bj7 bj7Var2 = this.c;
        return hashCode + (bj7Var2 != null ? bj7Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override // ah7
    public final void b(pu6 pu6Var) {
    }
}
