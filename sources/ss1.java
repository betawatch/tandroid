// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ss1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ts1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ vl9 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ jm9 n;

    public /* synthetic */ ss1(ts1 ts1Var, int i, boolean z, vl9 vl9Var, float f, float f2, jm9 jm9Var, byte b) {
        this.a = b;
        this.b = ts1Var;
        this.c = i;
        this.d = z;
        this.e = vl9Var;
        this.f = f;
        this.h = f2;
        this.n = jm9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                an.i3(new ss1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                break;
            default:
                rx1 rx1Var = this.b.s;
                ai0 U6 = rx1Var.U6(this.c, true);
                if (this.d) {
                    i = ((e) rx1Var).currentAccount;
                    fm9.d(rx1Var, this.e, U6, null, this.f, this.h, this.n, i, 1);
                    fm9.f();
                    break;
                }
                break;
        }
    }
}
