// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ho9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dp9 b;
    public final /* synthetic */ kl0 c;

    public /* synthetic */ ho9(dp9 dp9Var, kl0 kl0Var, byte b) {
        this.a = b;
        this.b = dp9Var;
        this.c = kl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kl0 kl0Var = this.c;
        dp9 dp9Var = this.b;
        switch (b) {
            case 0:
                View I1 = dp9Var.I1(kl0Var);
                if (I1 instanceof zs9) {
                    zs9 zs9Var = (zs9) I1;
                    zs9Var.A();
                    zs9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 1:
                dp9Var.f3(kl0Var);
                break;
            case 2:
                dp9Var.f3(kl0Var);
                break;
            case 3:
                dp9Var.g3(kl0Var);
                break;
            case 4:
                dp9Var.f3(kl0Var);
                break;
            default:
                dp9Var.f3(kl0Var);
                break;
        }
    }
}
