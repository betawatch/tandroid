// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ag3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public ag3(is4 is4Var, int i) {
        this.a = (is4Var.e & 1) != 0;
        this.b = e37.c(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ag3 ag3Var = (ag3) obj;
        return as2.a.c(this.b, ag3Var.b).c(this.a, ag3Var.a).e();
    }
}
