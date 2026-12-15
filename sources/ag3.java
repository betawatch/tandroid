// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ag3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public ag3(hs4 hs4Var, int i) {
        this.a = (hs4Var.e & 1) != 0;
        this.b = d37.c(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ag3 ag3Var = (ag3) obj;
        return as2.a.c(this.b, ag3Var.b).c(this.a, ag3Var.a).e();
    }
}
