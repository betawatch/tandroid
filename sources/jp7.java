// default package

import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class jp7 implements mn7 {
    public final float a;
    public final ip7 b;
    public final ip7 c;

    public jp7(float f, ip7 ip7Var, ip7 ip7Var2) {
        this.a = f;
        this.b = ip7Var;
        this.c = ip7Var2;
    }

    @Override // mn7
    public final et4 a() {
        return null;
    }

    @Override // mn7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jp7)) {
            return false;
        }
        jp7 jp7Var = (jp7) obj;
        return Float.compare(this.a, jp7Var.a) == 0 && Objects.equals(this.b, jp7Var.b) && Objects.equals(this.c, jp7Var.c);
    }

    public final int hashCode() {
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        ip7 ip7Var = this.b;
        int hashCode = (floatToIntBits + (ip7Var != null ? ip7Var.hashCode() : 0)) * 31;
        ip7 ip7Var2 = this.c;
        return hashCode + (ip7Var2 != null ? ip7Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override // mn7
    public final void b(a17 a17Var) {
    }
}
