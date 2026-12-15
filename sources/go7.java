// default package

import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class go7 implements jm7 {
    public final float a;
    public final fo7 b;
    public final fo7 c;

    public go7(float f, fo7 fo7Var, fo7 fo7Var2) {
        this.a = f;
        this.b = fo7Var;
        this.c = fo7Var2;
    }

    @Override // jm7
    public final is4 a() {
        return null;
    }

    @Override // jm7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof go7)) {
            return false;
        }
        go7 go7Var = (go7) obj;
        return Float.compare(this.a, go7Var.a) == 0 && Objects.equals(this.b, go7Var.b) && Objects.equals(this.c, go7Var.c);
    }

    public final int hashCode() {
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        fo7 fo7Var = this.b;
        int hashCode = (floatToIntBits + (fo7Var != null ? fo7Var.hashCode() : 0)) * 31;
        fo7 fo7Var2 = this.c;
        return hashCode + (fo7Var2 != null ? fo7Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override // jm7
    public final void b(rz6 rz6Var) {
    }
}
