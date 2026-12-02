// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class mq1 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ a99 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ o99 n;
    public final /* synthetic */ z77 r;
    public final /* synthetic */ ov1 s;

    public mq1(ov1 ov1Var, boolean z, boolean z2, int i, boolean z3, a99 a99Var, float f, float f2, o99 o99Var, z77 z77Var) {
        this.s = ov1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = a99Var;
        this.f = f;
        this.h = f2;
        this.n = o99Var;
        this.r = z77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        ov1 ov1Var = this.s;
        if (ov1Var.bd != null) {
            ov1Var.bd = null;
            if (this.b) {
                ov1Var.z6(new lq1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
            } else {
                ov1Var.z6(new xj1(this, this.r, (byte) 20));
            }
            ov1Var.M5(true);
        }
    }
}
