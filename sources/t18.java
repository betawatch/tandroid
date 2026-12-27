// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t18 implements qhe {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ bl3 d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ t18(boolean[] zArr, int[] iArr, boolean z, bl3 bl3Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = bl3Var;
        this.e = z2;
    }

    @Override // qhe
    public final void a(Object obj) {
        bl3 bl3Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i != 0 || zArr[0] || !this.c || (bl3Var = this.d) == null) {
            return;
        }
        y08 y08Var = (y08) bl3Var.b;
        if (y08Var.h) {
            return;
        }
        if (this.e) {
            y08Var.y1(1, true);
        }
        an.i3(new yz7(y08Var, (byte) 4), 150L);
    }
}
