// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ie3 extends oe3 implements Comparable {
    public final int e;
    public final int f;

    public ie3(int i, i8f i8fVar, int i2, le3 le3Var, int i3) {
        super(i, i8fVar, i2);
        this.e = dd8.c(i3, le3Var.B0) ? 1 : 0;
        this.f = this.d.b();
    }

    @Override // oe3
    public final int a() {
        return this.e;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f, ((ie3) obj).f);
    }
}
