// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class gw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jw9 b;

    public /* synthetic */ gw9(jw9 jw9Var, byte b) {
        this.a = b;
        this.b = jw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jw9 jw9Var = this.b;
        switch (b) {
            case 0:
                if (jw9Var.D2 >= 0) {
                    long uptimeMillis = (jw9Var.C2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && jw9Var.isFocused()) {
                        jw9Var.postDelayed(this, uptimeMillis);
                        break;
                    } else {
                        int i = jw9Var.D2;
                        jw9Var.D2 = -1;
                        jw9Var.setInputType(i);
                        break;
                    }
                }
                break;
            default:
                if (!fqd.g1()) {
                    jw9Var.K();
                    break;
                } else {
                    jw9Var.postDelayed(this, 100L);
                    break;
                }
        }
    }
}
