// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ne3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public ne3(np4 np4Var, int i) {
        this.a = (np4Var.e & 1) != 0;
        this.b = ow6.c(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ne3 ne3Var = (ne3) obj;
        return vq2.a.c(this.b, ne3Var.b).c(this.a, ne3Var.a).e();
    }
}
