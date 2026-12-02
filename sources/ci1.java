// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
