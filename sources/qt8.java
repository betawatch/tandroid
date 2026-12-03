// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class qt8 {
    public static final pt8 Companion = new pt8();
    public final int a;
    public final String b;

    public /* synthetic */ qt8(int i, int i2, String str) {
        if (3 != (i & 3)) {
            p2f.a(i, 3, ot8.a.d());
            throw null;
        }
        this.a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qt8)) {
            return false;
        }
        qt8 qt8Var = (qt8) obj;
        return this.a == qt8Var.a && pv5.a(this.b, qt8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a * 31);
    }

    public final String toString() {
        return "ProcessData(pid=" + this.a + ", uuid=" + this.b + ')';
    }

    public qt8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
