// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ke3 extends qe3 implements Comparable {
    public final int e;
    public final int f;

    public ke3(int i, y6c y6cVar, int i2, ne3 ne3Var, int i3) {
        super(i, y6cVar, i2);
        int i4;
        this.e = rw6.c(i3, ne3Var.B0) ? 1 : 0;
        jq4 jq4Var = this.d;
        int i5 = jq4Var.A;
        int i6 = -1;
        if (i5 != -1 && (i4 = jq4Var.B) != -1) {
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
