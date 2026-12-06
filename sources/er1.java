// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class er1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fr1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ib9 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ wb9 n;

    public /* synthetic */ er1(fr1 fr1Var, int i, boolean z, ib9 ib9Var, float f, float f2, wb9 wb9Var, byte b) {
        this.a = b;
        this.b = fr1Var;
        this.c = i;
        this.d = z;
        this.e = ib9Var;
        this.f = f;
        this.h = f2;
        this.n = wb9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                ul.f3(new er1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                break;
            default:
                gw1 gw1Var = this.b.s;
                mg0 L6 = gw1Var.L6(this.c, true);
                if (this.d) {
                    i = ((e) gw1Var).currentAccount;
                    sb9.d(gw1Var, this.e, L6, null, this.f, this.h, this.n, i, 1);
                    sb9.f();
                    break;
                }
                break;
        }
    }
}
