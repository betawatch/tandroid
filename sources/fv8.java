// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fv8 {
    public static final ev8 Companion = new ev8();
    public final int a;
    public final String b;

    public /* synthetic */ fv8(int i, int i2, String str) {
        if (3 != (i & 3)) {
            p4f.a(i, 3, dv8.a.d());
            throw null;
        }
        this.a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fv8)) {
            return false;
        }
        fv8 fv8Var = (fv8) obj;
        return this.a == fv8Var.a && dw5.a(this.b, fv8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a * 31);
    }

    public final String toString() {
        return "ProcessData(pid=" + this.a + ", uuid=" + this.b + ')';
    }

    public fv8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
