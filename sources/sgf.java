// default package

import android.util.Log;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class sgf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xx6 b;

    public /* synthetic */ sgf(xx6 xx6Var, byte b) {
        this.a = b;
        this.b = xx6Var;
    }

    public final void a(sj9 sj9Var) {
        byte b = this.a;
        xx6 xx6Var = this.b;
        hod hodVar = (hod) sj9Var;
        switch (b) {
            case 0:
                Status a = hodVar.a();
                int i = a.a;
                if (i != 0) {
                    ii6 ii6Var = xx6Var.a;
                    Log.w(ii6Var.a, ii6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + a.b, new Object[0]));
                }
                xx6Var.l = null;
                if (!xx6Var.h.isEmpty()) {
                    ke9 ke9Var = xx6Var.i;
                    yy3 yy3Var = xx6Var.j;
                    ke9Var.removeCallbacks(yy3Var);
                    ke9Var.postDelayed(yy3Var, 500L);
                    break;
                }
                break;
            default:
                Status a2 = hodVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    ii6 ii6Var2 = xx6Var.a;
                    Log.w(ii6Var2.a, ii6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + a2.b, new Object[0]));
                }
                xx6Var.k = null;
                if (!xx6Var.h.isEmpty()) {
                    ke9 ke9Var2 = xx6Var.i;
                    yy3 yy3Var2 = xx6Var.j;
                    ke9Var2.removeCallbacks(yy3Var2);
                    ke9Var2.postDelayed(yy3Var2, 500L);
                    break;
                }
                break;
        }
    }
}
