// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class fx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ix9 b;

    public /* synthetic */ fx9(ix9 ix9Var, byte b) {
        this.a = b;
        this.b = ix9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ix9 ix9Var = this.b;
        switch (b) {
            case 0:
                if (ix9Var.D2 >= 0) {
                    long uptimeMillis = (ix9Var.C2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && ix9Var.isFocused()) {
                        ix9Var.postDelayed(this, uptimeMillis);
                        break;
                    } else {
                        int i = ix9Var.D2;
                        ix9Var.D2 = -1;
                        ix9Var.setInputType(i);
                        break;
                    }
                }
                break;
            default:
                if (!ord.g1()) {
                    ix9Var.K();
                    break;
                } else {
                    ix9Var.postDelayed(this, 100L);
                    break;
                }
        }
    }
}
