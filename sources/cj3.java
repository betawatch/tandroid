// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class cj3 extends ij3 implements Comparable {
    public final int e;
    public final int f;

    public cj3(int i, rmc rmcVar, int i2, fj3 fj3Var, int i3) {
        super(i, rmcVar, i2);
        this.e = dg9.c(i3, fj3Var.B0) ? 1 : 0;
        this.f = this.d.b();
    }

    @Override // ij3
    public final int a() {
        return this.e;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f, ((cj3) obj).f);
    }
}
