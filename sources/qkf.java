// default package

import android.util.Log;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class qkf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d07 b;

    public /* synthetic */ qkf(d07 d07Var, byte b) {
        this.a = b;
        this.b = d07Var;
    }

    public final void a(an9 an9Var) {
        byte b = this.a;
        d07 d07Var = this.b;
        fsd fsdVar = (fsd) an9Var;
        switch (b) {
            case 0:
                Status a = fsdVar.a();
                int i = a.a;
                if (i != 0) {
                    zk6 zk6Var = d07Var.a;
                    Log.w(zk6Var.a, zk6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + a.b, new Object[0]));
                }
                d07Var.l = null;
                if (!d07Var.h.isEmpty()) {
                    xh9 xh9Var = d07Var.i;
                    uz3 uz3Var = d07Var.j;
                    xh9Var.removeCallbacks(uz3Var);
                    xh9Var.postDelayed(uz3Var, 500L);
                    break;
                }
                break;
            default:
                Status a2 = fsdVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    zk6 zk6Var2 = d07Var.a;
                    Log.w(zk6Var2.a, zk6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + a2.b, new Object[0]));
                }
                d07Var.k = null;
                if (!d07Var.h.isEmpty()) {
                    xh9 xh9Var2 = d07Var.i;
                    uz3 uz3Var2 = d07Var.j;
                    xh9Var2.removeCallbacks(uz3Var2);
                    xh9Var2.postDelayed(uz3Var2, 500L);
                    break;
                }
                break;
        }
    }
}
