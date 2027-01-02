// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class iq8 {
    public static final hq8 Companion = new hq8();
    public final int a;
    public final String b;

    public /* synthetic */ iq8(int i, int i2, String str) {
        if (3 != (i & 3)) {
            y6i.a(i, 3, gq8.a.d());
            throw null;
        }
        this.a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iq8)) {
            return false;
        }
        iq8 iq8Var = (iq8) obj;
        return this.a == iq8Var.a && mt5.a(this.b, iq8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a * 31);
    }

    public final String toString() {
        return "ProcessData(pid=" + this.a + ", uuid=" + this.b + ')';
    }

    public iq8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
