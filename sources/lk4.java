// default package

import android.content.SharedPreferences;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class lk4 {
    public final nd1 a;

    public lk4(nd1 nd1Var) {
        this.a = nd1Var;
    }

    public final void a() {
        nd1 nd1Var = this.a;
        Boolean bool = Boolean.TRUE;
        v73 v73Var = (v73) nd1Var.b;
        synchronized (v73Var) {
            v73Var.f = false;
            v73Var.g = bool;
            SharedPreferences.Editor edit = v73Var.a.edit();
            edit.putBoolean("firebase_crashlytics_collection_enabled", true);
            edit.apply();
            synchronized (v73Var.c) {
                try {
                    boolean a = v73Var.a();
                    boolean z = v73Var.e;
                    if (a) {
                        if (!z) {
                            v73Var.d.trySetResult(null);
                            v73Var.e = true;
                        }
                    } else if (z) {
                        v73Var.d = new TaskCompletionSource();
                        v73Var.e = false;
                    }
                } finally {
                }
            }
        }
    }

    public final void b(String str, String str2) {
        nd1 nd1Var = this.a;
        ((l13) ((v07) nd1Var.n).b).a(new kw2(nd1Var, str, str2, (byte) 1));
    }
}
