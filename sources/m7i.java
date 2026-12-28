// default package

import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class m7i {
    public final /* synthetic */ byte a;
    public final /* synthetic */ az6 b;

    public /* synthetic */ m7i(az6 az6Var, byte b) {
        this.a = b;
        this.b = az6Var;
    }

    public final void a(km9 km9Var) {
        byte b = this.a;
        az6 az6Var = this.b;
        bfg bfgVar = (bfg) km9Var;
        switch (b) {
            case 0:
                Status a = bfgVar.a();
                int i = a.a;
                if (i != 0) {
                    el6 el6Var = (el6) az6Var.b;
                    Log.w(el6Var.a, el6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + a.b, new Object[0]));
                }
                az6Var.l = null;
                if (!((ArrayDeque) az6Var.h).isEmpty()) {
                    gh9 gh9Var = (gh9) az6Var.i;
                    r04 r04Var = (r04) az6Var.j;
                    gh9Var.removeCallbacks(r04Var);
                    gh9Var.postDelayed(r04Var, 500L);
                    break;
                }
                break;
            default:
                Status a2 = bfgVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    el6 el6Var2 = (el6) az6Var.b;
                    Log.w(el6Var2.a, el6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + a2.b, new Object[0]));
                }
                az6Var.k = null;
                if (!((ArrayDeque) az6Var.h).isEmpty()) {
                    gh9 gh9Var2 = (gh9) az6Var.i;
                    r04 r04Var2 = (r04) az6Var.j;
                    gh9Var2.removeCallbacks(r04Var2);
                    gh9Var2.postDelayed(r04Var2, 500L);
                    break;
                }
                break;
        }
    }
}
