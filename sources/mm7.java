// default package

import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class mm7 implements pk7 {
    public final float a;
    public final lm7 b;
    public final lm7 c;

    public mm7(float f, lm7 lm7Var, lm7 lm7Var2) {
        this.a = f;
        this.b = lm7Var;
        this.c = lm7Var2;
    }

    @Override // pk7
    public final or4 a() {
        return null;
    }

    @Override // pk7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mm7)) {
            return false;
        }
        mm7 mm7Var = (mm7) obj;
        return Float.compare(this.a, mm7Var.a) == 0 && Objects.equals(this.b, mm7Var.b) && Objects.equals(this.c, mm7Var.c);
    }

    public final int hashCode() {
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        lm7 lm7Var = this.b;
        int hashCode = (floatToIntBits + (lm7Var != null ? lm7Var.hashCode() : 0)) * 31;
        lm7 lm7Var2 = this.c;
        return hashCode + (lm7Var2 != null ? lm7Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override // pk7
    public final void b(zx6 zx6Var) {
    }
}
