// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kr1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ nc9 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ bd9 n;

    public /* synthetic */ jr1(kr1 kr1Var, int i, boolean z, nc9 nc9Var, float f, float f2, bd9 bd9Var, byte b) {
        this.a = b;
        this.b = kr1Var;
        this.c = i;
        this.d = z;
        this.e = nc9Var;
        this.f = f;
        this.h = f2;
        this.n = bd9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                bm.g3(new jr1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                break;
            default:
                kw1 kw1Var = this.b.s;
                rg0 L6 = kw1Var.L6(this.c, true);
                if (this.d) {
                    i = ((e) kw1Var).currentAccount;
                    xc9.d(kw1Var, this.e, L6, null, this.f, this.h, this.n, i, 1);
                    xc9.f();
                    break;
                }
                break;
        }
    }
}
