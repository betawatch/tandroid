// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wv0 b;
    public final /* synthetic */ TwoStepVerificationActivity c;

    public /* synthetic */ lv0(wv0 wv0Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = wv0Var;
        this.c = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        wv0 wv0Var = this.b;
        switch (b) {
            case 0:
                wv0Var.l0.setLoading(false);
                wv0Var.presentFragment(twoStepVerificationActivity);
                break;
            default:
                wv0Var.e0.setLoading(false);
                wv0Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
