// default package

import android.util.Log;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class kdf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv6 b;

    public /* synthetic */ kdf(zv6 zv6Var, byte b) {
        this.a = b;
        this.b = zv6Var;
    }

    public final void a(ch9 ch9Var) {
        byte b = this.a;
        zv6 zv6Var = this.b;
        xkd xkdVar = (xkd) ch9Var;
        switch (b) {
            case 0:
                Status a = xkdVar.a();
                int i = a.a;
                if (i != 0) {
                    hg6 hg6Var = zv6Var.a;
                    Log.w(hg6Var.a, hg6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + a.b, new Object[0]));
                }
                zv6Var.l = null;
                if (!zv6Var.h.isEmpty()) {
                    tb9 tb9Var = zv6Var.i;
                    by3 by3Var = zv6Var.j;
                    tb9Var.removeCallbacks(by3Var);
                    tb9Var.postDelayed(by3Var, 500L);
                    break;
                }
                break;
            default:
                Status a2 = xkdVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    hg6 hg6Var2 = zv6Var.a;
                    Log.w(hg6Var2.a, hg6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + a2.b, new Object[0]));
                }
                zv6Var.k = null;
                if (!zv6Var.h.isEmpty()) {
                    tb9 tb9Var2 = zv6Var.i;
                    by3 by3Var2 = zv6Var.j;
                    tb9Var2.removeCallbacks(by3Var2);
                    tb9Var2.postDelayed(by3Var2, 500L);
                    break;
                }
                break;
        }
    }
}
