// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rs1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ss1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ wk9 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ kl9 n;

    public /* synthetic */ rs1(ss1 ss1Var, int i, boolean z, wk9 wk9Var, float f, float f2, kl9 kl9Var, byte b) {
        this.a = b;
        this.b = ss1Var;
        this.c = i;
        this.d = z;
        this.e = wk9Var;
        this.f = f;
        this.h = f2;
        this.n = kl9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                an.i3(new rs1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                break;
            default:
                qx1 qx1Var = this.b.s;
                ai0 U6 = qx1Var.U6(this.c, true);
                if (this.d) {
                    i = ((e) qx1Var).currentAccount;
                    gl9.d(qx1Var, this.e, U6, null, this.f, this.h, this.n, i, 1);
                    gl9.f();
                    break;
                }
                break;
        }
    }
}
