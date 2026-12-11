// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class nf3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public nf3(sr4 sr4Var, int i) {
        this.a = (sr4Var.e & 1) != 0;
        this.b = xz6.c(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        nf3 nf3Var = (nf3) obj;
        return or2.a.c(this.b, nf3Var.b).c(this.a, nf3Var.a).e();
    }
}
