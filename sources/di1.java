// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class di1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yi1 b;

    public /* synthetic */ di1(yi1 yi1Var, byte b) {
        this.a = b;
        this.b = yi1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yi1 yi1Var = this.b;
        switch (b) {
            case 0:
                yi1Var.getClass();
                zt2.v(null, 2131752217, c41.b0(yi1Var), R.raw.done, 36);
                break;
            default:
                yi1Var.Y0();
                break;
        }
    }
}
