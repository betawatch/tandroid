// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
