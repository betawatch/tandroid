// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class si3 extends yi3 implements Comparable {
    public final int e;
    public final int f;

    public si3(int i, i4e i4eVar, int i2, vi3 vi3Var, int i3) {
        super(i, i4eVar, i2);
        this.e = dd9.c(i3, vi3Var.B0) ? 1 : 0;
        this.f = this.d.b();
    }

    @Override // yi3
    public final int a() {
        return this.e;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f, ((si3) obj).f);
    }
}
