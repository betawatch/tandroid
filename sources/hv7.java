// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hv7 implements kt7 {
    public final float a;
    public final gv7 b;
    public final gv7 c;

    public hv7(float f, gv7 gv7Var, gv7 gv7Var2) {
        this.a = f;
        this.b = gv7Var;
        this.c = gv7Var2;
    }

    @Override // kt7
    public final cx4 a() {
        return null;
    }

    @Override // kt7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hv7)) {
            return false;
        }
        hv7 hv7Var = (hv7) obj;
        return Float.compare(this.a, hv7Var.a) == 0 && Objects.equals(this.b, hv7Var.b) && Objects.equals(this.c, hv7Var.c);
    }

    public final int hashCode() {
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        gv7 gv7Var = this.b;
        int hashCode = (floatToIntBits + (gv7Var != null ? gv7Var.hashCode() : 0)) * 31;
        gv7 gv7Var2 = this.c;
        return hashCode + (gv7Var2 != null ? gv7Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override // kt7
    public final void b(r67 r67Var) {
    }
}
