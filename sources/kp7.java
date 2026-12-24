// default package

import j$.util.Objects;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class kp7 implements nn7 {
    public final float a;
    public final jp7 b;
    public final jp7 c;

    public kp7(float f, jp7 jp7Var, jp7 jp7Var2) {
        this.a = f;
        this.b = jp7Var;
        this.c = jp7Var2;
    }

    @Override // nn7
    public final is4 a() {
        return null;
    }

    @Override // nn7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kp7)) {
            return false;
        }
        kp7 kp7Var = (kp7) obj;
        return Float.compare(this.a, kp7Var.a) == 0 && Objects.equals(this.b, kp7Var.b) && Objects.equals(this.c, kp7Var.c);
    }

    public final int hashCode() {
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        jp7 jp7Var = this.b;
        int hashCode = (floatToIntBits + (jp7Var != null ? jp7Var.hashCode() : 0)) * 31;
        jp7 jp7Var2 = this.c;
        return hashCode + (jp7Var2 != null ? jp7Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override // nn7
    public final void b(v07 v07Var) {
    }
}
