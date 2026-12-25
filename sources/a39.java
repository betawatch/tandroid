// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class a39 {
    public final String a;
    public final String b;
    public final int c;

    public a39(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a39)) {
            return false;
        }
        a39 a39Var = (a39) obj;
        return this.a.equals(a39Var.a) && this.b.equals(a39Var.b);
    }

    public final int hashCode() {
        return this.c;
    }
}
