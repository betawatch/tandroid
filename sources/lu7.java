// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lu7 implements cnc {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ yl4 d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ lu7(boolean[] zArr, int[] iArr, boolean z, yl4 yl4Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = yl4Var;
        this.e = z2;
    }

    @Override // cnc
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
        pt7 pt7Var = (pt7) yl4Var.b;
        if (pt7Var.h) {
            return;
        }
        if (this.e) {
            pt7Var.t1(1, true);
        }
        bm.g3(new os7(pt7Var, (byte) 3), 150L);
    }
}
