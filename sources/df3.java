// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class df3 extends jf3 implements Comparable {
    public final int e;
    public final int f;

    public df3(int i, r7c r7cVar, int i2, gf3 gf3Var, int i3) {
        super(i, r7cVar, i2);
        int i4;
        this.e = ny6.c(i3, gf3Var.B0) ? 1 : 0;
        dr4 dr4Var = this.d;
        int i5 = dr4Var.A;
        int i6 = -1;
        if (i5 != -1 && (i4 = dr4Var.B) != -1) {
            i6 = i5 * i4;
        }
        this.f = i6;
    }

    @Override // jf3
    public final int a() {
        return this.e;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f, ((df3) obj).f);
    }
}
