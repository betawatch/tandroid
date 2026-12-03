// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ef3 extends kf3 implements Comparable {
    public final int e;
    public final int f;

    public ef3(int i, r7c r7cVar, int i2, hf3 hf3Var, int i3) {
        super(i, r7cVar, i2);
        int i4;
        this.e = x07.c(i3, hf3Var.B0) ? 1 : 0;
        er4 er4Var = this.d;
        int i5 = er4Var.A;
        int i6 = -1;
        if (i5 != -1 && (i4 = er4Var.B) != -1) {
            i6 = i5 * i4;
        }
        this.f = i6;
    }

    @Override // kf3
    public final int a() {
        return this.e;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f, ((ef3) obj).f);
    }
}
