// default package

import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class pfh {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k57 b;

    public /* synthetic */ pfh(k57 k57Var, byte b) {
        this.a = b;
        this.b = k57Var;
    }

    public final void a(ru9 ru9Var) {
        byte b = this.a;
        k57 k57Var = this.b;
        gnf gnfVar = (gnf) ru9Var;
        switch (b) {
            case 0:
                Status a = gnfVar.a();
                int i = a.a;
                if (i != 0) {
                    jr6 jr6Var = (jr6) k57Var.b;
                    Log.w(jr6Var.a, jr6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + a.b, new Object[0]));
                }
                k57Var.l = null;
                if (!((ArrayDeque) k57Var.h).isEmpty()) {
                    mp9 mp9Var = (mp9) k57Var.i;
                    t34 t34Var = (t34) k57Var.j;
                    mp9Var.removeCallbacks(t34Var);
                    mp9Var.postDelayed(t34Var, 500L);
                    break;
                }
                break;
            default:
                Status a2 = gnfVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    jr6 jr6Var2 = (jr6) k57Var.b;
                    Log.w(jr6Var2.a, jr6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + a2.b, new Object[0]));
                }
                k57Var.k = null;
                if (!((ArrayDeque) k57Var.h).isEmpty()) {
                    mp9 mp9Var2 = (mp9) k57Var.i;
                    t34 t34Var2 = (t34) k57Var.j;
                    mp9Var2.removeCallbacks(t34Var2);
                    mp9Var2.postDelayed(t34Var2, 500L);
                    break;
                }
                break;
        }
    }
}
