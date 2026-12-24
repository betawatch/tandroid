// default package

import android.content.SharedPreferences;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class fm4 {
    public final je1 a;

    public fm4(je1 je1Var) {
        this.a = je1Var;
    }

    public final void a() {
        je1 je1Var = this.a;
        Boolean bool = Boolean.TRUE;
        f93 f93Var = (f93) je1Var.b;
        synchronized (f93Var) {
            f93Var.f = false;
            f93Var.g = bool;
            SharedPreferences.Editor edit = f93Var.a.edit();
            edit.putBoolean("firebase_crashlytics_collection_enabled", true);
            edit.apply();
            synchronized (f93Var.c) {
                try {
                    boolean a = f93Var.a();
                    boolean z = f93Var.e;
                    if (a) {
                        if (!z) {
                            f93Var.d.trySetResult(null);
                            f93Var.e = true;
                        }
                    } else if (z) {
                        f93Var.d = new TaskCompletionSource();
                        f93Var.e = false;
                    }
                } finally {
                }
            }
        }
    }

    public final void b(String str, String str2) {
        je1 je1Var = this.a;
        ((w23) ((b57) je1Var.n).b).a(new n13(je1Var, str, str2, (byte) 0));
    }
}
