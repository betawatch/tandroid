// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ck1 b;

    public /* synthetic */ hj1(ck1 ck1Var, byte b) {
        this.a = b;
        this.b = ck1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ck1 ck1Var = this.b;
        switch (b) {
            case 0:
                ck1Var.getClass();
                xv2.v(null, 2131752219, d51.b0(ck1Var), R.raw.done, 36);
                break;
            default:
                ck1Var.g1();
                break;
        }
    }
}
