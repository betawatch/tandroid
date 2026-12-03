// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
