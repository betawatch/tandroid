// default package

import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class lvf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t47 b;

    public /* synthetic */ lvf(t47 t47Var, byte b) {
        this.a = b;
        this.b = t47Var;
    }

    public final void a(eu9 eu9Var) {
        byte b = this.a;
        t47 t47Var = this.b;
        z2e z2eVar = (z2e) eu9Var;
        switch (b) {
            case 0:
                Status a = z2eVar.a();
                int i = a.a;
                if (i != 0) {
                    jq6 jq6Var = (jq6) t47Var.b;
                    Log.w(jq6Var.a, jq6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + a.b, new Object[0]));
                }
                t47Var.l = null;
                if (!((ArrayDeque) t47Var.h).isEmpty()) {
                    yo9 yo9Var = (yo9) t47Var.i;
                    r24 r24Var = (r24) t47Var.j;
                    yo9Var.removeCallbacks(r24Var);
                    yo9Var.postDelayed(r24Var, 500L);
                    break;
                }
                break;
            default:
                Status a2 = z2eVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    jq6 jq6Var2 = (jq6) t47Var.b;
                    Log.w(jq6Var2.a, jq6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + a2.b, new Object[0]));
                }
                t47Var.k = null;
                if (!((ArrayDeque) t47Var.h).isEmpty()) {
                    yo9 yo9Var2 = (yo9) t47Var.i;
                    r24 r24Var2 = (r24) t47Var.j;
                    yo9Var2.removeCallbacks(r24Var2);
                    yo9Var2.postDelayed(r24Var2, 500L);
                    break;
                }
                break;
        }
    }
}
