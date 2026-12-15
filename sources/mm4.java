// default package

import android.content.SharedPreferences;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class mm4 {
    public final ne1 a;

    public mm4(ne1 ne1Var) {
        this.a = ne1Var;
    }

    public final void a() {
        ne1 ne1Var = this.a;
        Boolean bool = Boolean.TRUE;
        k93 k93Var = (k93) ne1Var.b;
        synchronized (k93Var) {
            k93Var.f = false;
            k93Var.g = bool;
            SharedPreferences.Editor edit = k93Var.a.edit();
            edit.putBoolean("firebase_crashlytics_collection_enabled", true);
            edit.apply();
            synchronized (k93Var.c) {
                try {
                    boolean a = k93Var.a();
                    boolean z = k93Var.e;
                    if (a) {
                        if (!z) {
                            k93Var.d.trySetResult(null);
                            k93Var.e = true;
                        }
                    } else if (z) {
                        k93Var.d = new TaskCompletionSource();
                        k93Var.e = false;
                    }
                } finally {
                }
            }
        }
    }

    public final void b(String str, String str2) {
        ne1 ne1Var = this.a;
        ((y23) ((y37) ne1Var.n).b).a(new ip1(ne1Var, str, str2, (byte) 29));
    }
}
