// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ut7 implements glc {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ so4 d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ ut7(boolean[] zArr, int[] iArr, boolean z, so4 so4Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = so4Var;
        this.e = z2;
    }

    @Override // glc
    public final void a(Object obj) {
        so4 so4Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i != 0 || zArr[0] || !this.c || (so4Var = this.d) == null) {
            return;
        }
        zs7 zs7Var = (zs7) so4Var.b;
        if (zs7Var.h) {
            return;
        }
        if (this.e) {
            zs7Var.s1(1, true);
        }
        bm.g3(new zr7(zs7Var, (byte) 3), 150L);
    }
}
