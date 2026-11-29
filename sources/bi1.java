// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi1 b;

    public /* synthetic */ bi1(wi1 wi1Var, byte b) {
        this.a = b;
        this.b = wi1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wi1 wi1Var = this.b;
        switch (b) {
            case 0:
                wi1Var.getClass();
                ht2.v(null, 2131752193, d41.b0(wi1Var), R.raw.done, 36);
                break;
            default:
                wi1Var.Y0();
                break;
        }
    }
}
