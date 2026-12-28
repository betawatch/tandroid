// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class eo7 implements hm7 {
    public final float a;
    public final do7 b;
    public final do7 c;

    public eo7(float f, do7 do7Var, do7 do7Var2) {
        this.a = f;
        this.b = do7Var;
        this.c = do7Var2;
    }

    @Override // hm7
    public final dt4 a() {
        return null;
    }

    @Override // hm7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof eo7)) {
            return false;
        }
        eo7 eo7Var = (eo7) obj;
        return Float.compare(this.a, eo7Var.a) == 0 && Objects.equals(this.b, eo7Var.b) && Objects.equals(this.c, eo7Var.c);
    }

    public final int hashCode() {
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        do7 do7Var = this.b;
        int hashCode = (floatToIntBits + (do7Var != null ? do7Var.hashCode() : 0)) * 31;
        do7 do7Var2 = this.c;
        return hashCode + (do7Var2 != null ? do7Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override // hm7
    public final void b(tz6 tz6Var) {
    }
}
