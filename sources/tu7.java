// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tu7 implements ws7 {
    public final float a;
    public final su7 b;
    public final su7 c;

    public tu7(float f, su7 su7Var, su7 su7Var2) {
        this.a = f;
        this.b = su7Var;
        this.c = su7Var2;
    }

    @Override // ws7
    public final bx4 a() {
        return null;
    }

    @Override // ws7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof tu7)) {
            return false;
        }
        tu7 tu7Var = (tu7) obj;
        return Float.compare(this.a, tu7Var.a) == 0 && Objects.equals(this.b, tu7Var.b) && Objects.equals(this.c, tu7Var.c);
    }

    public final int hashCode() {
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        su7 su7Var = this.b;
        int hashCode = (floatToIntBits + (su7Var != null ? su7Var.hashCode() : 0)) * 31;
        su7 su7Var2 = this.c;
        return hashCode + (su7Var2 != null ? su7Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override // ws7
    public final void b(d67 d67Var) {
    }
}
