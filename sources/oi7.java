// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class oi7 implements rg7 {
    public final float a;
    public final ni7 b;
    public final ni7 c;

    public oi7(float f, ni7 ni7Var, ni7 ni7Var2) {
        this.a = f;
        this.b = ni7Var;
        this.c = ni7Var2;
    }

    @Override // rg7
    public final wo4 a() {
        return null;
    }

    @Override // rg7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof oi7)) {
            return false;
        }
        oi7 oi7Var = (oi7) obj;
        return Float.compare(this.a, oi7Var.a) == 0 && Objects.equals(this.b, oi7Var.b) && Objects.equals(this.c, oi7Var.c);
    }

    public final int hashCode() {
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        ni7 ni7Var = this.b;
        int hashCode = (floatToIntBits + (ni7Var != null ? ni7Var.hashCode() : 0)) * 31;
        ni7 ni7Var2 = this.c;
        return hashCode + (ni7Var2 != null ? ni7Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override // rg7
    public final void b(vu6 vu6Var) {
    }
}
