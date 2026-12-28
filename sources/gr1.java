// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hr1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ vc9 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ id9 n;

    public /* synthetic */ gr1(hr1 hr1Var, int i, boolean z, vc9 vc9Var, float f, float f2, id9 id9Var, byte b) {
        this.a = b;
        this.b = hr1Var;
        this.c = i;
        this.d = z;
        this.e = vc9Var;
        this.f = f;
        this.h = f2;
        this.n = id9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                nm.i3(new gr1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                break;
            default:
                yv1 yv1Var = this.b.s;
                hh0 U6 = yv1Var.U6(this.c, true);
                if (this.d) {
                    i = ((e) yv1Var).currentAccount;
                    ed9.d(yv1Var, this.e, U6, null, this.f, this.h, this.n, i, 1);
                    ed9.f();
                    break;
                }
                break;
        }
    }
}
