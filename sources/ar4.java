// default package

import android.content.SharedPreferences;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ar4 {
    public final xf1 a;

    public ar4(xf1 xf1Var) {
        this.a = xf1Var;
    }

    public final void a() {
        xf1 xf1Var = this.a;
        Boolean bool = Boolean.TRUE;
        lb3 lb3Var = (lb3) xf1Var.b;
        synchronized (lb3Var) {
            lb3Var.f = false;
            lb3Var.g = bool;
            SharedPreferences.Editor edit = lb3Var.a.edit();
            edit.putBoolean("firebase_crashlytics_collection_enabled", true);
            edit.apply();
            synchronized (lb3Var.c) {
                try {
                    boolean a = lb3Var.a();
                    boolean z = lb3Var.e;
                    if (a) {
                        if (!z) {
                            lb3Var.d.trySetResult(null);
                            lb3Var.e = true;
                        }
                    } else if (z) {
                        lb3Var.d = new TaskCompletionSource();
                        lb3Var.e = false;
                    }
                } finally {
                }
            }
        }
    }

    public final void b(String str, String str2) {
        xf1 xf1Var = this.a;
        ((x43) ((fa7) xf1Var.n).b).a(new o33(xf1Var, str, str2, (byte) 0));
    }
}
