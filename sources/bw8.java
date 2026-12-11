// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class bw8 {
    public static final aw8 Companion = new aw8();
    public final int a;
    public final String b;

    public /* synthetic */ bw8(int i, int i2, String str) {
        if (3 != (i & 3)) {
            b5f.a(i, 3, zv8.a.d());
            throw null;
        }
        this.a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bw8)) {
            return false;
        }
        bw8 bw8Var = (bw8) obj;
        return this.a == bw8Var.a && fx5.a(this.b, bw8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a * 31);
    }

    public final String toString() {
        return "ProcessData(pid=" + this.a + ", uuid=" + this.b + ')';
    }

    public bw8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
