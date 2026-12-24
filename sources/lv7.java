// default package

import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class lv7 implements ot7 {
    public final float a;
    public final kv7 b;
    public final kv7 c;

    public lv7(float f, kv7 kv7Var, kv7 kv7Var2) {
        this.a = f;
        this.b = kv7Var;
        this.c = kv7Var2;
    }

    @Override // ot7
    public final ix4 a() {
        return null;
    }

    @Override // ot7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lv7)) {
            return false;
        }
        lv7 lv7Var = (lv7) obj;
        return Float.compare(this.a, lv7Var.a) == 0 && Objects.equals(this.b, lv7Var.b) && Objects.equals(this.c, lv7Var.c);
    }

    public final int hashCode() {
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        kv7 kv7Var = this.b;
        int hashCode = (floatToIntBits + (kv7Var != null ? kv7Var.hashCode() : 0)) * 31;
        kv7 kv7Var2 = this.c;
        return hashCode + (kv7Var2 != null ? kv7Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override // ot7
    public final void b(y67 y67Var) {
    }
}
