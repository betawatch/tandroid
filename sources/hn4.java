// default package

import android.content.SharedPreferences;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class hn4 {
    public final qe1 a;

    public hn4(qe1 qe1Var) {
        this.a = qe1Var;
    }

    public final void a() {
        qe1 qe1Var = this.a;
        Boolean bool = Boolean.TRUE;
        q83 q83Var = (q83) qe1Var.b;
        synchronized (q83Var) {
            q83Var.f = false;
            q83Var.g = bool;
            SharedPreferences.Editor edit = q83Var.a.edit();
            edit.putBoolean("firebase_crashlytics_collection_enabled", true);
            edit.apply();
            synchronized (q83Var.c) {
                try {
                    boolean a = q83Var.a();
                    boolean z = q83Var.e;
                    if (a) {
                        if (!z) {
                            q83Var.d.trySetResult(null);
                            q83Var.e = true;
                        }
                    } else if (z) {
                        q83Var.d = new TaskCompletionSource();
                        q83Var.e = false;
                    }
                } finally {
                }
            }
        }
    }

    public final void b(String str, String str2) {
        qe1 qe1Var = this.a;
        ((e23) ((d57) qe1Var.n).b).a(new ex2(qe1Var, str, str2, (byte) 1));
    }
}
