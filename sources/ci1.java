// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ci1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi1 b;

    public /* synthetic */ ci1(xi1 xi1Var, byte b) {
        this.a = b;
        this.b = xi1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xi1 xi1Var = this.b;
        switch (b) {
            case 0:
                xi1Var.getClass();
                wt2.v(null, 2131752217, b41.b0(xi1Var), R.raw.done, 36);
                break;
            default:
                xi1Var.Y0();
                break;
        }
    }
}
