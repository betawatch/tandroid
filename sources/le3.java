// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class le3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public le3(kq4 kq4Var, int i) {
        this.a = (kq4Var.e & 1) != 0;
        this.b = sw6.c(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        le3 le3Var = (le3) obj;
        return sq2.a.c(this.b, le3Var.b).c(this.a, le3Var.a).e();
    }
}
