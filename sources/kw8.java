// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class kw8 {
    public static final jw8 Companion = new jw8();
    public final int a;
    public final String b;

    public /* synthetic */ kw8(int i, int i2, String str) {
        if (3 != (i & 3)) {
            k5f.a(i, 3, iw8.a.d());
            throw null;
        }
        this.a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kw8)) {
            return false;
        }
        kw8 kw8Var = (kw8) obj;
        return this.a == kw8Var.a && hx5.a(this.b, kw8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a * 31);
    }

    public final String toString() {
        return "ProcessData(pid=" + this.a + ", uuid=" + this.b + ')';
    }

    public kw8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
