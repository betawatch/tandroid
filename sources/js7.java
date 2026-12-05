// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class js7 implements fkc {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ qj4 d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ js7(boolean[] zArr, int[] iArr, boolean z, qj4 qj4Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = qj4Var;
        this.e = z2;
    }

    @Override // fkc
    public final void a(Object obj) {
        qj4 qj4Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i != 0 || zArr[0] || !this.c || (qj4Var = this.d) == null) {
            return;
        }
        lr7 lr7Var = (lr7) qj4Var.b;
        if (lr7Var.h) {
            return;
        }
        if (this.e) {
            lr7Var.n1(1, true);
        }
        pl.f3(new lq7(lr7Var, (byte) 5), 150L);
    }
}
