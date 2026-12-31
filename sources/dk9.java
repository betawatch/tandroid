// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class dk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk9 b;

    public /* synthetic */ dk9(gk9 gk9Var, byte b) {
        this.a = b;
        this.b = gk9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gk9 gk9Var = this.b;
        switch (b) {
            case 0:
                if (gk9Var.D2 >= 0) {
                    long uptimeMillis = (gk9Var.C2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && gk9Var.isFocused()) {
                        gk9Var.postDelayed(this, uptimeMillis);
                        break;
                    } else {
                        int i = gk9Var.D2;
                        gk9Var.D2 = -1;
                        gk9Var.setInputType(i);
                        break;
                    }
                }
                break;
            default:
                if (!ave.g1()) {
                    gk9Var.K();
                    break;
                } else {
                    gk9Var.postDelayed(this, 100L);
                    break;
                }
        }
    }
}
