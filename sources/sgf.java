// default package

import android.util.Log;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class sgf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zx6 b;

    public /* synthetic */ sgf(zx6 zx6Var, byte b) {
        this.a = b;
        this.b = zx6Var;
    }

    public final void a(tj9 tj9Var) {
        byte b = this.a;
        zx6 zx6Var = this.b;
        hod hodVar = (hod) tj9Var;
        switch (b) {
            case 0:
                Status a = hodVar.a();
                int i = a.a;
                if (i != 0) {
                    ki6 ki6Var = zx6Var.a;
                    Log.w(ki6Var.a, ki6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + a.b, new Object[0]));
                }
                zx6Var.l = null;
                if (!zx6Var.h.isEmpty()) {
                    le9 le9Var = zx6Var.i;
                    zy3 zy3Var = zx6Var.j;
                    le9Var.removeCallbacks(zy3Var);
                    le9Var.postDelayed(zy3Var, 500L);
                    break;
                }
                break;
            default:
                Status a2 = hodVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    ki6 ki6Var2 = zx6Var.a;
                    Log.w(ki6Var2.a, ki6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + a2.b, new Object[0]));
                }
                zx6Var.k = null;
                if (!zx6Var.h.isEmpty()) {
                    le9 le9Var2 = zx6Var.i;
                    zy3 zy3Var2 = zx6Var.j;
                    le9Var2.removeCallbacks(zy3Var2);
                    le9Var2.postDelayed(zy3Var2, 500L);
                    break;
                }
                break;
        }
    }
}
