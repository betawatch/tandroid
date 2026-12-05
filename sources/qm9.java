// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class qm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tm9 b;

    public /* synthetic */ qm9(tm9 tm9Var, byte b) {
        this.a = b;
        this.b = tm9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tm9 tm9Var = this.b;
        switch (b) {
            case 0:
                if (tm9Var.A2 >= 0) {
                    long uptimeMillis = (tm9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && tm9Var.isFocused()) {
                        tm9Var.postDelayed(this, uptimeMillis);
                        break;
                    } else {
                        int i = tm9Var.A2;
                        tm9Var.A2 = -1;
                        tm9Var.setInputType(i);
                        break;
                    }
                }
                break;
            default:
                if (!lvb.f1()) {
                    tm9Var.K();
                    break;
                } else {
                    tm9Var.postDelayed(this, 100L);
                    break;
                }
        }
    }
}
