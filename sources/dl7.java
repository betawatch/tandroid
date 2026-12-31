// default package

import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class dl7 implements gj7 {
    public final float a;
    public final cl7 b;
    public final cl7 c;

    public dl7(float f, cl7 cl7Var, cl7 cl7Var2) {
        this.a = f;
        this.b = cl7Var;
        this.c = cl7Var2;
    }

    @Override // gj7
    public final qq4 a() {
        return null;
    }

    @Override // gj7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dl7)) {
            return false;
        }
        dl7 dl7Var = (dl7) obj;
        return Float.compare(this.a, dl7Var.a) == 0 && Objects.equals(this.b, dl7Var.b) && Objects.equals(this.c, dl7Var.c);
    }

    public final int hashCode() {
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        cl7 cl7Var = this.b;
        int hashCode = (floatToIntBits + (cl7Var != null ? cl7Var.hashCode() : 0)) * 31;
        cl7 cl7Var2 = this.c;
        return hashCode + (cl7Var2 != null ? cl7Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override // gj7
    public final void b(cx6 cx6Var) {
    }
}
