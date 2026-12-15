// default package

import android.util.Log;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class elf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j07 b;

    public /* synthetic */ elf(j07 j07Var, byte b) {
        this.a = b;
        this.b = j07Var;
    }

    public final void a(gn9 gn9Var) {
        byte b = this.a;
        j07 j07Var = this.b;
        tsd tsdVar = (tsd) gn9Var;
        switch (b) {
            case 0:
                Status a = tsdVar.a();
                int i = a.a;
                if (i != 0) {
                    el6 el6Var = j07Var.a;
                    Log.w(el6Var.a, el6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + a.b, new Object[0]));
                }
                j07Var.l = null;
                if (!j07Var.h.isEmpty()) {
                    di9 di9Var = j07Var.i;
                    xz3 xz3Var = j07Var.j;
                    di9Var.removeCallbacks(xz3Var);
                    di9Var.postDelayed(xz3Var, 500L);
                    break;
                }
                break;
            default:
                Status a2 = tsdVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    el6 el6Var2 = j07Var.a;
                    Log.w(el6Var2.a, el6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + a2.b, new Object[0]));
                }
                j07Var.k = null;
                if (!j07Var.h.isEmpty()) {
                    di9 di9Var2 = j07Var.i;
                    xz3 xz3Var2 = j07Var.j;
                    di9Var2.removeCallbacks(xz3Var2);
                    di9Var2.postDelayed(xz3Var2, 500L);
                    break;
                }
                break;
        }
    }
}
