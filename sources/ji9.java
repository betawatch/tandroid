// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ji9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mi9 b;

    public /* synthetic */ ji9(mi9 mi9Var, byte b) {
        this.a = b;
        this.b = mi9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mi9 mi9Var = this.b;
        switch (b) {
            case 0:
                if (mi9Var.A2 >= 0) {
                    long uptimeMillis = (mi9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && mi9Var.isFocused()) {
                        mi9Var.postDelayed(this, uptimeMillis);
                        break;
                    } else {
                        int i = mi9Var.A2;
                        mi9Var.A2 = -1;
                        mi9Var.setInputType(i);
                        break;
                    }
                }
                break;
            default:
                if (!pqb.f1()) {
                    mi9Var.J();
                    break;
                } else {
                    mi9Var.postDelayed(this, 100L);
                    break;
                }
        }
    }
}
