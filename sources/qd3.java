// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qd3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public qd3(np4 np4Var, int i) {
        this.a = (np4Var.e & 1) != 0;
        this.b = uv6.c(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        qd3 qd3Var = (qd3) obj;
        return zp2.a.c(this.b, qd3Var.b).c(this.a, qd3Var.a).e();
    }
}
