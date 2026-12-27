// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class j49 {
    public static final i49 Companion = new i49();
    public final int a;
    public final String b;

    public /* synthetic */ j49(int i, int i2, String str) {
        if (3 != (i & 3)) {
            q2h.a(i, 3, h49.a.d());
            throw null;
        }
        this.a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j49)) {
            return false;
        }
        j49 j49Var = (j49) obj;
        return this.a == j49Var.a && g46.a(this.b, j49Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a * 31);
    }

    public final String toString() {
        return "ProcessData(pid=" + this.a + ", uuid=" + this.b + ')';
    }

    public j49(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
