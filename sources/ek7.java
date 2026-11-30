// default package

import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ek7 implements di7 {
    public final float a;
    public final dk7 b;
    public final dk7 c;

    public ek7(float f, dk7 dk7Var, dk7 dk7Var2) {
        this.a = f;
        this.b = dk7Var;
        this.c = dk7Var2;
    }

    @Override // di7
    public final np4 a() {
        return null;
    }

    @Override // di7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ek7)) {
            return false;
        }
        ek7 ek7Var = (ek7) obj;
        return Float.compare(this.a, ek7Var.a) == 0 && Objects.equals(this.b, ek7Var.b) && Objects.equals(this.c, ek7Var.c);
    }

    public final int hashCode() {
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        dk7 dk7Var = this.b;
        int hashCode = (floatToIntBits + (dk7Var != null ? dk7Var.hashCode() : 0)) * 31;
        dk7 dk7Var2 = this.c;
        return hashCode + (dk7Var2 != null ? dk7Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override // di7
    public final void b(rv6 rv6Var) {
    }
}
