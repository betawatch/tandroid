// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jf3 extends pf3 implements Comparable {
    public final int e;
    public final int f;

    public jf3(int i, l9c l9cVar, int i2, mf3 mf3Var, int i3) {
        super(i, l9cVar, i2);
        int i4;
        this.e = ez6.c(i3, mf3Var.B0) ? 1 : 0;
        or4 or4Var = this.d;
        int i5 = or4Var.A;
        int i6 = -1;
        if (i5 != -1 && (i4 = or4Var.B) != -1) {
            i6 = i5 * i4;
        }
        this.f = i6;
    }

    @Override // pf3
    public final int a() {
        return this.e;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f, ((jf3) obj).f);
    }
}
