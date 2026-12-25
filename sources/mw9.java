// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class mw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pw9 b;

    public /* synthetic */ mw9(pw9 pw9Var, byte b) {
        this.a = b;
        this.b = pw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pw9 pw9Var = this.b;
        switch (b) {
            case 0:
                if (pw9Var.D2 >= 0) {
                    long uptimeMillis = (pw9Var.C2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && pw9Var.isFocused()) {
                        pw9Var.postDelayed(this, uptimeMillis);
                        break;
                    } else {
                        int i = pw9Var.D2;
                        pw9Var.D2 = -1;
                        pw9Var.setInputType(i);
                        break;
                    }
                }
                break;
            default:
                if (!d7c.g1()) {
                    pw9Var.K();
                    break;
                } else {
                    pw9Var.postDelayed(this, 100L);
                    break;
                }
        }
    }
}
