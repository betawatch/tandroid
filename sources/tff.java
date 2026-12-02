// default package

import android.util.Log;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class tff {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fx6 b;

    public /* synthetic */ tff(fx6 fx6Var, byte b) {
        this.a = b;
        this.b = fx6Var;
    }

    public final void a(dj9 dj9Var) {
        byte b = this.a;
        fx6 fx6Var = this.b;
        ind indVar = (ind) dj9Var;
        switch (b) {
            case 0:
                Status a = indVar.a();
                int i = a.a;
                if (i != 0) {
                    oh6 oh6Var = fx6Var.a;
                    Log.w(oh6Var.a, oh6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + a.b, new Object[0]));
                }
                fx6Var.l = null;
                if (!fx6Var.h.isEmpty()) {
                    vd9 vd9Var = fx6Var.i;
                    ey3 ey3Var = fx6Var.j;
                    vd9Var.removeCallbacks(ey3Var);
                    vd9Var.postDelayed(ey3Var, 500L);
                    break;
                }
                break;
            default:
                Status a2 = indVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    oh6 oh6Var2 = fx6Var.a;
                    Log.w(oh6Var2.a, oh6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + a2.b, new Object[0]));
                }
                fx6Var.k = null;
                if (!fx6Var.h.isEmpty()) {
                    vd9 vd9Var2 = fx6Var.i;
                    ey3 ey3Var2 = fx6Var.j;
                    vd9Var2.removeCallbacks(ey3Var2);
                    vd9Var2.postDelayed(ey3Var2, 500L);
                    break;
                }
                break;
        }
    }
}
