// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ir1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ec9 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ sc9 n;

    public /* synthetic */ hr1(ir1 ir1Var, int i, boolean z, ec9 ec9Var, float f, float f2, sc9 sc9Var, byte b) {
        this.a = b;
        this.b = ir1Var;
        this.c = i;
        this.d = z;
        this.e = ec9Var;
        this.f = f;
        this.h = f2;
        this.n = sc9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                am.g3(new hr1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                break;
            default:
                hw1 hw1Var = this.b.s;
                rg0 M6 = hw1Var.M6(this.c, true);
                if (this.d) {
                    i = ((e) hw1Var).currentAccount;
                    oc9.d(hw1Var, this.e, M6, null, this.f, this.h, this.n, i, 1);
                    oc9.f();
                    break;
                }
                break;
        }
    }
}
