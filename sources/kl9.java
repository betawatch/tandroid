// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class kl9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nl9 b;

    public /* synthetic */ kl9(nl9 nl9Var, byte b) {
        this.a = b;
        this.b = nl9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nl9 nl9Var = this.b;
        switch (b) {
            case 0:
                if (nl9Var.A2 >= 0) {
                    long uptimeMillis = (nl9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && nl9Var.isFocused()) {
                        nl9Var.postDelayed(this, uptimeMillis);
                        break;
                    } else {
                        int i = nl9Var.A2;
                        nl9Var.A2 = -1;
                        nl9Var.setInputType(i);
                        break;
                    }
                }
                break;
            default:
                if (!xtb.f1()) {
                    nl9Var.K();
                    break;
                } else {
                    nl9Var.postDelayed(this, 100L);
                    break;
                }
        }
    }
}
