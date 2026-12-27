// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ti3 extends zi3 implements Comparable {
    public final int e;
    public final int f;

    public ti3(int i, v5e v5eVar, int i2, wi3 wi3Var, int i3) {
        super(i, v5eVar, i2);
        this.e = de9.c(i3, wi3Var.B0) ? 1 : 0;
        this.f = this.d.b();
    }

    @Override // zi3
    public final int a() {
        return this.e;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f, ((ti3) obj).f);
    }
}
