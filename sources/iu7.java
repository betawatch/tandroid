// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iu7 implements xmc {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ xl4 d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ iu7(boolean[] zArr, int[] iArr, boolean z, xl4 xl4Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = xl4Var;
        this.e = z2;
    }

    @Override // xmc
    public final void a(Object obj) {
        xl4 xl4Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i != 0 || zArr[0] || !this.c || (xl4Var = this.d) == null) {
            return;
        }
        mt7 mt7Var = (mt7) xl4Var.b;
        if (mt7Var.h) {
            return;
        }
        if (this.e) {
            mt7Var.t1(1, true);
        }
        bm.g3(new ls7(mt7Var, (byte) 3), 150L);
    }
}
