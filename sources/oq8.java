// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class oq8 {
    public static final nq8 Companion = new nq8();
    public final int a;
    public final String b;

    public /* synthetic */ oq8(int i, int i2, String str) {
        if (3 != (i & 3)) {
            tye.a(i, 3, mq8.a.d());
            throw null;
        }
        this.a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oq8)) {
            return false;
        }
        oq8 oq8Var = (oq8) obj;
        return this.a == oq8Var.a && us5.a(this.b, oq8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a * 31);
    }

    public final String toString() {
        return "ProcessData(pid=" + this.a + ", uuid=" + this.b + ')';
    }

    public oq8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
