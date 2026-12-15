// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ju7 implements zmc {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ yl4 d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ ju7(boolean[] zArr, int[] iArr, boolean z, yl4 yl4Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = yl4Var;
        this.e = z2;
    }

    @Override // zmc
    public final void a(Object obj) {
        yl4 yl4Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i != 0 || zArr[0] || !this.c || (yl4Var = this.d) == null) {
            return;
        }
        nt7 nt7Var = (nt7) yl4Var.b;
        if (nt7Var.h) {
            return;
        }
        if (this.e) {
            nt7Var.t1(1, true);
        }
        bm.g3(new ms7(nt7Var, (byte) 3), 150L);
    }
}
