// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class it7 implements xkc {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ fj4 d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ it7(boolean[] zArr, int[] iArr, boolean z, fj4 fj4Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = fj4Var;
        this.e = z2;
    }

    @Override // xkc
    public final void a(Object obj) {
        fj4 fj4Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i != 0 || zArr[0] || !this.c || (fj4Var = this.d) == null) {
            return;
        }
        ms7 ms7Var = (ms7) fj4Var.b;
        if (ms7Var.h) {
            return;
        }
        if (this.e) {
            ms7Var.u1(1, true);
        }
        am.g3(new mr7(ms7Var, (byte) 3), 150L);
    }
}
