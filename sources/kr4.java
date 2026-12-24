// default package

import android.content.SharedPreferences;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class kr4 {
    public final eg1 a;

    public kr4(eg1 eg1Var) {
        this.a = eg1Var;
    }

    public final void a() {
        eg1 eg1Var = this.a;
        Boolean bool = Boolean.TRUE;
        ub3 ub3Var = (ub3) eg1Var.b;
        synchronized (ub3Var) {
            ub3Var.f = false;
            ub3Var.g = bool;
            SharedPreferences.Editor edit = ub3Var.a.edit();
            edit.putBoolean("firebase_crashlytics_collection_enabled", true);
            edit.apply();
            synchronized (ub3Var.c) {
                try {
                    boolean a = ub3Var.a();
                    boolean z = ub3Var.e;
                    if (a) {
                        if (!z) {
                            ub3Var.d.trySetResult(null);
                            ub3Var.e = true;
                        }
                    } else if (z) {
                        ub3Var.d = new TaskCompletionSource();
                        ub3Var.e = false;
                    }
                } finally {
                }
            }
        }
    }

    public final void b(String str, String str2) {
        eg1 eg1Var = this.a;
        ((g53) ((bb7) eg1Var.n).b).a(new x33(eg1Var, str, str2, (byte) 0));
    }
}
