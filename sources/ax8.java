// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ax8 {
    public static final zw8 Companion = new zw8();
    public final int a;
    public final String b;

    public /* synthetic */ ax8(int i, int i2, String str) {
        if (3 != (i & 3)) {
            v6f.a(i, 3, yw8.a.d());
            throw null;
        }
        this.a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ax8)) {
            return false;
        }
        ax8 ax8Var = (ax8) obj;
        return this.a == ax8Var.a && by5.a(this.b, ax8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a * 31);
    }

    public final String toString() {
        return "ProcessData(pid=" + this.a + ", uuid=" + this.b + ')';
    }

    public ax8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
