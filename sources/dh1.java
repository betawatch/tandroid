// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dh1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yh1 b;

    public /* synthetic */ dh1(yh1 yh1Var, byte b) {
        this.a = b;
        this.b = yh1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yh1 yh1Var = this.b;
        switch (b) {
            case 0:
                yh1Var.getClass();
                ls2.u(null, 2131752217, e31.b0(yh1Var), R.raw.done, 36);
                break;
            default:
                yh1Var.X0();
                break;
        }
    }
}
