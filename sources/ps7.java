// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ps7 implements mkc {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ xu4 d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ ps7(boolean[] zArr, int[] iArr, boolean z, xu4 xu4Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = xu4Var;
        this.e = z2;
    }

    @Override // mkc
    public final void a(Object obj) {
        xu4 xu4Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i != 0 || zArr[0] || !this.c || (xu4Var = this.d) == null) {
            return;
        }
        rr7 rr7Var = (rr7) xu4Var.b;
        if (rr7Var.h) {
            return;
        }
        if (this.e) {
            rr7Var.q1(1, true);
        }
        ul.f3(new rq7(rr7Var, (byte) 5), 150L);
    }
}
