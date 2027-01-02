// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class iq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jq1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ o59 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ a69 n;

    public /* synthetic */ iq1(jq1 jq1Var, int i, boolean z, o59 o59Var, float f, float f2, a69 a69Var, byte b) {
        this.a = b;
        this.b = jq1Var;
        this.c = i;
        this.d = z;
        this.e = o59Var;
        this.f = f;
        this.h = f2;
        this.n = a69Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                pm.i3(new iq1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                break;
            default:
                ku1 ku1Var = this.b.s;
                ah0 U6 = ku1Var.U6(this.c, true);
                if (this.d) {
                    i = ((e) ku1Var).currentAccount;
                    w59.d(ku1Var, this.e, U6, null, this.f, this.h, this.n, i, 1);
                    w59.f();
                    break;
                }
                break;
        }
    }
}
