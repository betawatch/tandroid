// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mq1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ y89 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ m99 n;

    public /* synthetic */ lq1(mq1 mq1Var, int i, boolean z, y89 y89Var, float f, float f2, m99 m99Var, byte b) {
        this.a = b;
        this.b = mq1Var;
        this.c = i;
        this.d = z;
        this.e = y89Var;
        this.f = f;
        this.h = f2;
        this.n = m99Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                gl.e3(new lq1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                break;
            default:
                ov1 ov1Var = this.b.s;
                tf0 K6 = ov1Var.K6(this.c, true);
                if (this.d) {
                    i = ((e) ov1Var).currentAccount;
                    i99.d(ov1Var, this.e, K6, null, this.f, this.h, this.n, i, 1);
                    i99.f();
                    break;
                }
                break;
        }
    }
}
