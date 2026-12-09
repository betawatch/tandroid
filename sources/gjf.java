// default package

import android.util.Log;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class gjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uz6 b;

    public /* synthetic */ gjf(uz6 uz6Var, byte b) {
        this.a = b;
        this.b = uz6Var;
    }

    public final void a(em9 em9Var) {
        byte b = this.a;
        uz6 uz6Var = this.b;
        uqd uqdVar = (uqd) em9Var;
        switch (b) {
            case 0:
                Status a = uqdVar.a();
                int i = a.a;
                if (i != 0) {
                    ek6 ek6Var = uz6Var.a;
                    Log.w(ek6Var.a, ek6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + a.b, new Object[0]));
                }
                uz6Var.l = null;
                if (!uz6Var.h.isEmpty()) {
                    eh9 eh9Var = uz6Var.i;
                    iz3 iz3Var = uz6Var.j;
                    eh9Var.removeCallbacks(iz3Var);
                    eh9Var.postDelayed(iz3Var, 500L);
                    break;
                }
                break;
            default:
                Status a2 = uqdVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    ek6 ek6Var2 = uz6Var.a;
                    Log.w(ek6Var2.a, ek6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + a2.b, new Object[0]));
                }
                uz6Var.k = null;
                if (!uz6Var.h.isEmpty()) {
                    eh9 eh9Var2 = uz6Var.i;
                    iz3 iz3Var2 = uz6Var.j;
                    eh9Var2.removeCallbacks(iz3Var2);
                    eh9Var2.postDelayed(iz3Var2, 500L);
                    break;
                }
                break;
        }
    }
}
