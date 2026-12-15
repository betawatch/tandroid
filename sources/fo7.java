// default package

import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class fo7 implements im7 {
    public final float a;
    public final eo7 b;
    public final eo7 c;

    public fo7(float f, eo7 eo7Var, eo7 eo7Var2) {
        this.a = f;
        this.b = eo7Var;
        this.c = eo7Var2;
    }

    @Override // im7
    public final hs4 a() {
        return null;
    }

    @Override // im7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fo7)) {
            return false;
        }
        fo7 fo7Var = (fo7) obj;
        return Float.compare(this.a, fo7Var.a) == 0 && Objects.equals(this.b, fo7Var.b) && Objects.equals(this.c, fo7Var.c);
    }

    public final int hashCode() {
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        eo7 eo7Var = this.b;
        int hashCode = (floatToIntBits + (eo7Var != null ? eo7Var.hashCode() : 0)) * 31;
        eo7 eo7Var2 = this.c;
        return hashCode + (eo7Var2 != null ? eo7Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override // im7
    public final void b(qz6 qz6Var) {
    }
}
