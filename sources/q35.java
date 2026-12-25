// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class q35 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final nl2 e;

    public q35(String str, String str2, String str3, String str4, nl2 nl2Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = nl2Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q35)) {
            return false;
        }
        q35 q35Var = (q35) obj;
        return this.a.equals(q35Var.a) && this.b.equals(q35Var.b) && this.c.equals(q35Var.c) && this.d.equals(q35Var.d) && this.e == q35Var.e;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
