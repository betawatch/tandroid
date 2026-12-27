// default package

import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ehh {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y57 b;

    public /* synthetic */ ehh(y57 y57Var, byte b) {
        this.a = b;
        this.b = y57Var;
    }

    public final void a(qv9 qv9Var) {
        byte b = this.a;
        y57 y57Var = this.b;
        vof vofVar = (vof) qv9Var;
        switch (b) {
            case 0:
                Status a = vofVar.a();
                int i = a.a;
                if (i != 0) {
                    lr6 lr6Var = (lr6) y57Var.b;
                    Log.w(lr6Var.a, lr6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + a.b, new Object[0]));
                }
                y57Var.l = null;
                if (!((ArrayDeque) y57Var.h).isEmpty()) {
                    lq9 lq9Var = (lq9) y57Var.i;
                    u34 u34Var = (u34) y57Var.j;
                    lq9Var.removeCallbacks(u34Var);
                    lq9Var.postDelayed(u34Var, 500L);
                    break;
                }
                break;
            default:
                Status a2 = vofVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    lr6 lr6Var2 = (lr6) y57Var.b;
                    Log.w(lr6Var2.a, lr6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + a2.b, new Object[0]));
                }
                y57Var.k = null;
                if (!((ArrayDeque) y57Var.h).isEmpty()) {
                    lq9 lq9Var2 = (lq9) y57Var.i;
                    u34 u34Var2 = (u34) y57Var.j;
                    lq9Var2.removeCallbacks(u34Var2);
                    lq9Var2.postDelayed(u34Var2, 500L);
                    break;
                }
                break;
        }
    }
}
