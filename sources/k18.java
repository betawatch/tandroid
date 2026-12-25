// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class k18 implements cxc {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ci3 d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ k18(boolean[] zArr, int[] iArr, boolean z, ci3 ci3Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = ci3Var;
        this.e = z2;
    }

    @Override // cxc
    public final void a(Object obj) {
        ci3 ci3Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i != 0 || zArr[0] || !this.c || (ci3Var = this.d) == null) {
            return;
        }
        o08 o08Var = (o08) ci3Var.a;
        if (o08Var.h) {
            return;
        }
        if (this.e) {
            o08Var.y1(1, true);
        }
        cn.h3(new oz7(o08Var, (byte) 4), 150L);
    }
}
