// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class io7 implements lm7 {
    public final float a;
    public final ho7 b;
    public final ho7 c;

    public io7(float f, ho7 ho7Var, ho7 ho7Var2) {
        this.a = f;
        this.b = ho7Var;
        this.c = ho7Var2;
    }

    @Override // lm7
    public final is4 a() {
        return null;
    }

    @Override // lm7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof io7)) {
            return false;
        }
        io7 io7Var = (io7) obj;
        return Float.compare(this.a, io7Var.a) == 0 && Objects.equals(this.b, io7Var.b) && Objects.equals(this.c, io7Var.c);
    }

    public final int hashCode() {
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        ho7 ho7Var = this.b;
        int hashCode = (floatToIntBits + (ho7Var != null ? ho7Var.hashCode() : 0)) * 31;
        ho7 ho7Var2 = this.c;
        return hashCode + (ho7Var2 != null ? ho7Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override // lm7
    public final void b(tz6 tz6Var) {
    }
}
