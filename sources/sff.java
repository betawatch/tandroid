// default package

import android.util.Log;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class sff {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gx6 b;

    public /* synthetic */ sff(gx6 gx6Var, byte b) {
        this.a = b;
        this.b = gx6Var;
    }

    public final void a(dj9 dj9Var) {
        byte b = this.a;
        gx6 gx6Var = this.b;
        hnd hndVar = (hnd) dj9Var;
        switch (b) {
            case 0:
                Status a = hndVar.a();
                int i = a.a;
                if (i != 0) {
                    ph6 ph6Var = gx6Var.a;
                    Log.w(ph6Var.a, ph6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + a.b, new Object[0]));
                }
                gx6Var.l = null;
                if (!gx6Var.h.isEmpty()) {
                    ud9 ud9Var = gx6Var.i;
                    fy3 fy3Var = gx6Var.j;
                    ud9Var.removeCallbacks(fy3Var);
                    ud9Var.postDelayed(fy3Var, 500L);
                    break;
                }
                break;
            default:
                Status a2 = hndVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    ph6 ph6Var2 = gx6Var.a;
                    Log.w(ph6Var2.a, ph6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + a2.b, new Object[0]));
                }
                gx6Var.k = null;
                if (!gx6Var.h.isEmpty()) {
                    ud9 ud9Var2 = gx6Var.i;
                    fy3 fy3Var2 = gx6Var.j;
                    ud9Var2.removeCallbacks(fy3Var2);
                    ud9Var2.postDelayed(fy3Var2, 500L);
                    break;
                }
                break;
        }
    }
}
