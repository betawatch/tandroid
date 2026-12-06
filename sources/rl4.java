// default package

import android.content.SharedPreferences;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class rl4 {
    public final fe1 a;

    public rl4(fe1 fe1Var) {
        this.a = fe1Var;
    }

    public final void a() {
        fe1 fe1Var = this.a;
        Boolean bool = Boolean.TRUE;
        t83 t83Var = (t83) fe1Var.b;
        synchronized (t83Var) {
            t83Var.f = false;
            t83Var.g = bool;
            SharedPreferences.Editor edit = t83Var.a.edit();
            edit.putBoolean("firebase_crashlytics_collection_enabled", true);
            edit.apply();
            synchronized (t83Var.c) {
                try {
                    boolean a = t83Var.a();
                    boolean z = t83Var.e;
                    if (a) {
                        if (!z) {
                            t83Var.d.trySetResult(null);
                            t83Var.e = true;
                        }
                    } else if (z) {
                        t83Var.d = new TaskCompletionSource();
                        t83Var.e = false;
                    }
                } finally {
                }
            }
        }
    }

    public final void b(String str, String str2) {
        fe1 fe1Var = this.a;
        ((j23) ((f27) fe1Var.n).b).a(new ix2(fe1Var, str, str2, (byte) 1));
    }
}
