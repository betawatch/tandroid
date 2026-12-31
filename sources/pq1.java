// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qq1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ c99 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ p99 n;

    public /* synthetic */ pq1(qq1 qq1Var, int i, boolean z, c99 c99Var, float f, float f2, p99 p99Var, byte b) {
        this.a = b;
        this.b = qq1Var;
        this.c = i;
        this.d = z;
        this.e = c99Var;
        this.f = f;
        this.h = f2;
        this.n = p99Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                pm.i3(new pq1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                break;
            default:
                wu1 wu1Var = this.b.s;
                bh0 U6 = wu1Var.U6(this.c, true);
                if (this.d) {
                    i = ((e) wu1Var).currentAccount;
                    l99.d(wu1Var, this.e, U6, null, this.f, this.h, this.n, i, 1);
                    l99.f();
                    break;
                }
                break;
        }
    }
}
