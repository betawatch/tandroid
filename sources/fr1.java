// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gr1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ jd9 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ xd9 n;

    public /* synthetic */ fr1(gr1 gr1Var, int i, boolean z, jd9 jd9Var, float f, float f2, xd9 xd9Var, byte b) {
        this.a = b;
        this.b = gr1Var;
        this.c = i;
        this.d = z;
        this.e = jd9Var;
        this.f = f;
        this.h = f2;
        this.n = xd9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                bm.g3(new fr1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                break;
            default:
                gw1 gw1Var = this.b.s;
                rg0 K6 = gw1Var.K6(this.c, true);
                if (this.d) {
                    i = ((e) gw1Var).currentAccount;
                    td9.d(gw1Var, this.e, K6, null, this.f, this.h, this.n, i, 1);
                    td9.f();
                    break;
                }
                break;
        }
    }
}
