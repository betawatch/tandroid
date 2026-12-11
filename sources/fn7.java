// default package

import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class fn7 implements il7 {
    public final float a;
    public final en7 b;
    public final en7 c;

    public fn7(float f, en7 en7Var, en7 en7Var2) {
        this.a = f;
        this.b = en7Var;
        this.c = en7Var2;
    }

    @Override // il7
    public final sr4 a() {
        return null;
    }

    @Override // il7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fn7)) {
            return false;
        }
        fn7 fn7Var = (fn7) obj;
        return Float.compare(this.a, fn7Var.a) == 0 && Objects.equals(this.b, fn7Var.b) && Objects.equals(this.c, fn7Var.c);
    }

    public final int hashCode() {
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        en7 en7Var = this.b;
        int hashCode = (floatToIntBits + (en7Var != null ? en7Var.hashCode() : 0)) * 31;
        en7 en7Var2 = this.c;
        return hashCode + (en7Var2 != null ? en7Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override // il7
    public final void b(sy6 sy6Var) {
    }
}
