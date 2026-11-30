// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class pd3 extends vd3 implements Comparable {
    public final int e;
    public final int f;

    public pd3(int i, r5c r5cVar, int i2, sd3 sd3Var, int i3) {
        super(i, r5cVar, i2);
        int i4;
        this.e = uv6.c(i3, sd3Var.B0) ? 1 : 0;
        np4 np4Var = this.d;
        int i5 = np4Var.A;
        int i6 = -1;
        if (i5 != -1 && (i4 = np4Var.B) != -1) {
            i6 = i5 * i4;
        }
        this.f = i6;
    }

    @Override // vd3
    public final int a() {
        return this.e;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f, ((pd3) obj).f);
    }
}
