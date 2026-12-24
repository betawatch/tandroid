// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class mx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ px9 b;

    public /* synthetic */ mx9(px9 px9Var, byte b) {
        this.a = b;
        this.b = px9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        px9 px9Var = this.b;
        switch (b) {
            case 0:
                if (px9Var.D2 >= 0) {
                    long uptimeMillis = (px9Var.C2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && px9Var.isFocused()) {
                        px9Var.postDelayed(this, uptimeMillis);
                        break;
                    } else {
                        int i = px9Var.D2;
                        px9Var.D2 = -1;
                        px9Var.setInputType(i);
                        break;
                    }
                }
                break;
            default:
                if (!l8c.g1()) {
                    px9Var.K();
                    break;
                } else {
                    px9Var.postDelayed(this, 100L);
                    break;
                }
        }
    }
}
