// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mq1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ a99 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ o99 n;

    public /* synthetic */ lq1(mq1 mq1Var, int i, boolean z, a99 a99Var, float f, float f2, o99 o99Var, byte b) {
        this.a = b;
        this.b = mq1Var;
        this.c = i;
        this.d = z;
        this.e = a99Var;
        this.f = f;
        this.h = f2;
        this.n = o99Var;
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
                tf0 L6 = ov1Var.L6(this.c, true);
                if (this.d) {
                    i = ((e) ov1Var).currentAccount;
                    k99.d(ov1Var, this.e, L6, null, this.f, this.h, this.n, i, 1);
                    k99.f();
                    break;
                }
                break;
        }
    }
}
