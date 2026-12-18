// default package

import android.content.SharedPreferences;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class dq4 {
    public final ef1 a;

    public dq4(ef1 ef1Var) {
        this.a = ef1Var;
    }

    public final void a() {
        ef1 ef1Var = this.a;
        Boolean bool = Boolean.TRUE;
        qa3 qa3Var = (qa3) ef1Var.b;
        synchronized (qa3Var) {
            qa3Var.f = false;
            qa3Var.g = bool;
            SharedPreferences.Editor edit = qa3Var.a.edit();
            edit.putBoolean("firebase_crashlytics_collection_enabled", true);
            edit.apply();
            synchronized (qa3Var.c) {
                try {
                    boolean a = qa3Var.a();
                    boolean z = qa3Var.e;
                    if (a) {
                        if (!z) {
                            qa3Var.d.trySetResult(null);
                            qa3Var.e = true;
                        }
                    } else if (z) {
                        qa3Var.d = new TaskCompletionSource();
                        qa3Var.e = false;
                    }
                } finally {
                }
            }
        }
    }

    public final void b(String str, String str2) {
        ef1 ef1Var = this.a;
        ((d43) ((p97) ef1Var.n).b).a(new hq1(ef1Var, str, str2, (byte) 29));
    }
}
