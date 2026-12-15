// default package

import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class co7 implements fm7 {
    public final float a;
    public final bo7 b;
    public final bo7 c;

    public co7(float f, bo7 bo7Var, bo7 bo7Var2) {
        this.a = f;
        this.b = bo7Var;
        this.c = bo7Var2;
    }

    @Override // fm7
    public final fs4 a() {
        return null;
    }

    @Override // fm7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof co7)) {
            return false;
        }
        co7 co7Var = (co7) obj;
        return Float.compare(this.a, co7Var.a) == 0 && Objects.equals(this.b, co7Var.b) && Objects.equals(this.c, co7Var.c);
    }

    public final int hashCode() {
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        bo7 bo7Var = this.b;
        int hashCode = (floatToIntBits + (bo7Var != null ? bo7Var.hashCode() : 0)) * 31;
        bo7 bo7Var2 = this.c;
        return hashCode + (bo7Var2 != null ? bo7Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override // fm7
    public final void b(nz6 nz6Var) {
    }
}
