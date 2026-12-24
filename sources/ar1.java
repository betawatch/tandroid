// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ar1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ br1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ hf9 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ vf9 n;

    public /* synthetic */ ar1(br1 br1Var, int i, boolean z, hf9 hf9Var, float f, float f2, vf9 vf9Var, byte b) {
        this.a = b;
        this.b = br1Var;
        this.c = i;
        this.d = z;
        this.e = hf9Var;
        this.f = f;
        this.h = f2;
        this.n = vf9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                bm.h3(new ar1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                break;
            default:
                zv1 zv1Var = this.b.s;
                rg0 K6 = zv1Var.K6(this.c, true);
                if (this.d) {
                    i = ((e) zv1Var).currentAccount;
                    rf9.d(zv1Var, this.e, K6, null, this.f, this.h, this.n, i, 1);
                    rf9.f();
                    break;
                }
                break;
        }
    }
}
