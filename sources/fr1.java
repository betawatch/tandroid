// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gr1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ gd9 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ ud9 n;

    public /* synthetic */ fr1(gr1 gr1Var, int i, boolean z, gd9 gd9Var, float f, float f2, ud9 ud9Var, byte b) {
        this.a = b;
        this.b = gr1Var;
        this.c = i;
        this.d = z;
        this.e = gd9Var;
        this.f = f;
        this.h = f2;
        this.n = ud9Var;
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
                    qd9.d(gw1Var, this.e, K6, null, this.f, this.h, this.n, i, 1);
                    qd9.f();
                    break;
                }
                break;
        }
    }
}
