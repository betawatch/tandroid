// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class o49 {
    public static final n49 Companion = new n49();
    public final int a;
    public final String b;

    public /* synthetic */ o49(int i, int i2, String str) {
        if (3 != (i & 3)) {
            pjf.a(i, 3, m49.a.d());
            throw null;
        }
        this.a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o49)) {
            return false;
        }
        o49 o49Var = (o49) obj;
        return this.a == o49Var.a && n46.a(this.b, o49Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a * 31);
    }

    public final String toString() {
        return "ProcessData(pid=" + this.a + ", uuid=" + this.b + ')';
    }

    public o49(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
