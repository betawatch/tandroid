// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class tp9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp9 b;

    public /* synthetic */ tp9(wp9 wp9Var, byte b) {
        this.a = b;
        this.b = wp9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wp9 wp9Var = this.b;
        switch (b) {
            case 0:
                if (wp9Var.D2 >= 0) {
                    long uptimeMillis = (wp9Var.C2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && wp9Var.isFocused()) {
                        wp9Var.postDelayed(this, uptimeMillis);
                        break;
                    } else {
                        int i = wp9Var.D2;
                        wp9Var.D2 = -1;
                        wp9Var.setInputType(i);
                        break;
                    }
                }
                break;
            default:
                if (!yle.g1()) {
                    wp9Var.K();
                    break;
                } else {
                    wp9Var.postDelayed(this, 100L);
                    break;
                }
        }
    }
}
