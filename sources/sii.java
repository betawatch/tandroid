// default package

import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class sii {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw6 b;

    public /* synthetic */ sii(kw6 kw6Var, byte b) {
        this.a = b;
        this.b = kw6Var;
    }

    public final void a(qi9 qi9Var) {
        byte b = this.a;
        kw6 kw6Var = this.b;
        lqg lqgVar = (lqg) qi9Var;
        switch (b) {
            case 0:
                Status a = lqgVar.a();
                int i = a.a;
                if (i != 0) {
                    ii6 ii6Var = (ii6) kw6Var.b;
                    Log.w(ii6Var.a, ii6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + a.b, new Object[0]));
                }
                kw6Var.l = null;
                if (!((ArrayDeque) kw6Var.h).isEmpty()) {
                    od9 od9Var = (od9) kw6Var.i;
                    bz3 bz3Var = (bz3) kw6Var.j;
                    od9Var.removeCallbacks(bz3Var);
                    od9Var.postDelayed(bz3Var, 500L);
                    break;
                }
                break;
            default:
                Status a2 = lqgVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    ii6 ii6Var2 = (ii6) kw6Var.b;
                    Log.w(ii6Var2.a, ii6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + a2.b, new Object[0]));
                }
                kw6Var.k = null;
                if (!((ArrayDeque) kw6Var.h).isEmpty()) {
                    od9 od9Var2 = (od9) kw6Var.i;
                    bz3 bz3Var2 = (bz3) kw6Var.j;
                    od9Var2.removeCallbacks(bz3Var2);
                    od9Var2.postDelayed(bz3Var2, 500L);
                    break;
                }
                break;
        }
    }
}
