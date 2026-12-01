// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ke3 extends qe3 implements Comparable {
    public final int e;
    public final int f;

    public ke3(int i, w6c w6cVar, int i2, ne3 ne3Var, int i3) {
        super(i, w6cVar, i2);
        int i4;
        this.e = sw6.c(i3, ne3Var.B0) ? 1 : 0;
        kq4 kq4Var = this.d;
        int i5 = kq4Var.A;
        int i6 = -1;
        if (i5 != -1 && (i4 = kq4Var.B) != -1) {
            i6 = i5 * i4;
        }
        this.f = i6;
    }

    @Override // qe3
    public final int a() {
        return this.e;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f, ((ke3) obj).f);
    }
}
