// default package

import j$.util.Objects;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class fl7 implements ej7 {
    public final float a;
    public final el7 b;
    public final el7 c;

    public fl7(float f, el7 el7Var, el7 el7Var2) {
        this.a = f;
        this.b = el7Var;
        this.c = el7Var2;
    }

    @Override // ej7
    public final jq4 a() {
        return null;
    }

    @Override // ej7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fl7)) {
            return false;
        }
        fl7 fl7Var = (fl7) obj;
        return Float.compare(this.a, fl7Var.a) == 0 && Objects.equals(this.b, fl7Var.b) && Objects.equals(this.c, fl7Var.c);
    }

    public final int hashCode() {
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        el7 el7Var = this.b;
        int hashCode = (floatToIntBits + (el7Var != null ? el7Var.hashCode() : 0)) * 31;
        el7 el7Var2 = this.c;
        return hashCode + (el7Var2 != null ? el7Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override // ej7
    public final void b(ow6 ow6Var) {
    }
}
