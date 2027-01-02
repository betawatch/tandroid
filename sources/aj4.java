// default package

import android.content.SharedPreferences;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class aj4 {
    public final vd1 a;

    public aj4(vd1 vd1Var) {
        this.a = vd1Var;
    }

    public final void a() {
        vd1 vd1Var = this.a;
        Boolean bool = Boolean.TRUE;
        x53 x53Var = (x53) vd1Var.b;
        synchronized (x53Var) {
            x53Var.f = false;
            x53Var.g = bool;
            SharedPreferences.Editor edit = x53Var.a.edit();
            edit.putBoolean("firebase_crashlytics_collection_enabled", true);
            edit.apply();
            synchronized (x53Var.c) {
                try {
                    boolean a = x53Var.a();
                    boolean z = x53Var.e;
                    if (a) {
                        if (!z) {
                            x53Var.d.trySetResult(null);
                            x53Var.e = true;
                        }
                    } else if (z) {
                        x53Var.d = new TaskCompletionSource();
                        x53Var.e = false;
                    }
                } finally {
                }
            }
        }
    }

    public final void b(String str, String str2) {
        vd1 vd1Var = this.a;
        ((pz2) ((yy6) vd1Var.n).b).a(new qu2(vd1Var, str, str2, (byte) 1));
    }
}
