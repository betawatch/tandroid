// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l08 implements yvc {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ah3 d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ l08(boolean[] zArr, int[] iArr, boolean z, ah3 ah3Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = ah3Var;
        this.e = z2;
    }

    @Override // yvc
    public final void a(Object obj) {
        ah3 ah3Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i != 0 || zArr[0] || !this.c || (ah3Var = this.d) == null) {
            return;
        }
        pz7 pz7Var = (pz7) ah3Var.a;
        if (pz7Var.h) {
            return;
        }
        if (this.e) {
            pz7Var.A1(1, true);
        }
        cm.g3(new qy7(pz7Var, (byte) 3), 150L);
    }
}
