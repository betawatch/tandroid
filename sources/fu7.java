// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fu7 implements qmc {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ vl4 d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ fu7(boolean[] zArr, int[] iArr, boolean z, vl4 vl4Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = vl4Var;
        this.e = z2;
    }

    @Override // qmc
    public final void a(Object obj) {
        vl4 vl4Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i != 0 || zArr[0] || !this.c || (vl4Var = this.d) == null) {
            return;
        }
        jt7 jt7Var = (jt7) vl4Var.b;
        if (jt7Var.h) {
            return;
        }
        if (this.e) {
            jt7Var.t1(1, true);
        }
        bm.g3(new is7(jt7Var, (byte) 3), 150L);
    }
}
