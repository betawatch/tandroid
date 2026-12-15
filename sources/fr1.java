// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gr1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ md9 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ ae9 n;

    public /* synthetic */ fr1(gr1 gr1Var, int i, boolean z, md9 md9Var, float f, float f2, ae9 ae9Var, byte b) {
        this.a = b;
        this.b = gr1Var;
        this.c = i;
        this.d = z;
        this.e = md9Var;
        this.f = f;
        this.h = f2;
        this.n = ae9Var;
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
                    wd9.d(gw1Var, this.e, K6, null, this.f, this.h, this.n, i, 1);
                    wd9.f();
                    break;
                }
                break;
        }
    }
}
