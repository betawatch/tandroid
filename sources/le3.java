// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class le3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public le3(jq4 jq4Var, int i) {
        this.a = (jq4Var.e & 1) != 0;
        this.b = rw6.c(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        le3 le3Var = (le3) obj;
        return sq2.a.c(this.b, le3Var.b).c(this.a, le3Var.a).e();
    }
}
