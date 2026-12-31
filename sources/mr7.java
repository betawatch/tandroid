// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class mr7 implements yjf {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ lh3 d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ mr7(boolean[] zArr, int[] iArr, boolean z, lh3 lh3Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = lh3Var;
        this.e = z2;
    }

    @Override // yjf
    public final void a(Object obj) {
        lh3 lh3Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i != 0 || zArr[0] || !this.c || (lh3Var = this.d) == null) {
            return;
        }
        rq7 rq7Var = (rq7) lh3Var.b;
        if (rq7Var.h) {
            return;
        }
        if (this.e) {
            rq7Var.y1(1, true);
        }
        pm.i3(new rp7(rq7Var, (byte) 4), 150L);
    }
}
