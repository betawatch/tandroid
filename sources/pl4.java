// default package

import android.content.SharedPreferences;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class pl4 {
    public final ae1 a;

    public pl4(ae1 ae1Var) {
        this.a = ae1Var;
    }

    public final void a() {
        ae1 ae1Var = this.a;
        Boolean bool = Boolean.TRUE;
        o83 o83Var = (o83) ae1Var.b;
        synchronized (o83Var) {
            o83Var.f = false;
            o83Var.g = bool;
            SharedPreferences.Editor edit = o83Var.a.edit();
            edit.putBoolean("firebase_crashlytics_collection_enabled", true);
            edit.apply();
            synchronized (o83Var.c) {
                try {
                    boolean a = o83Var.a();
                    boolean z = o83Var.e;
                    if (a) {
                        if (!z) {
                            o83Var.d.trySetResult(null);
                            o83Var.e = true;
                        }
                    } else if (z) {
                        o83Var.d = new TaskCompletionSource();
                        o83Var.e = false;
                    }
                } finally {
                }
            }
        }
    }

    public final void b(String str, String str2) {
        ae1 ae1Var = this.a;
        ((e23) ((z17) ae1Var.n).b).a(new dx2(ae1Var, str, str2, (byte) 1));
    }
}
