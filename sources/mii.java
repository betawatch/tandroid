// default package

import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class mii {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cu6 b;

    public /* synthetic */ mii(cu6 cu6Var, byte b) {
        this.a = b;
        this.b = cu6Var;
    }

    public final void a(ve9 ve9Var) {
        byte b = this.a;
        cu6 cu6Var = this.b;
        fqg fqgVar = (fqg) ve9Var;
        switch (b) {
            case 0:
                Status a = fqgVar.a();
                int i = a.a;
                if (i != 0) {
                    dg6 dg6Var = (dg6) cu6Var.b;
                    Log.w(dg6Var.a, dg6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + a.b, new Object[0]));
                }
                cu6Var.l = null;
                if (!((ArrayDeque) cu6Var.h).isEmpty()) {
                    v99 v99Var = (v99) cu6Var.i;
                    ox3 ox3Var = (ox3) cu6Var.j;
                    v99Var.removeCallbacks(ox3Var);
                    v99Var.postDelayed(ox3Var, 500L);
                    break;
                }
                break;
            default:
                Status a2 = fqgVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    dg6 dg6Var2 = (dg6) cu6Var.b;
                    Log.w(dg6Var2.a, dg6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + a2.b, new Object[0]));
                }
                cu6Var.k = null;
                if (!((ArrayDeque) cu6Var.h).isEmpty()) {
                    v99 v99Var2 = (v99) cu6Var.i;
                    ox3 ox3Var2 = (ox3) cu6Var.j;
                    v99Var2.removeCallbacks(ox3Var2);
                    v99Var2.postDelayed(ox3Var2, 500L);
                    break;
                }
                break;
        }
    }
}
