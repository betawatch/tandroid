package androidx.car.app.utils;

import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.IOnDoneCallback;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class e {
    public static IOnDoneCallback a() {
        final n08 n08Var = null;
        return new IOnDoneCallback.Stub(n08Var) { // from class: androidx.car.app.utils.RemoteUtils$1
            final /* synthetic */ n08 val$callback;

            @Override // androidx.car.app.IOnDoneCallback
            public void onFailure(q41 q41Var) {
                throw null;
            }

            @Override // androidx.car.app.IOnDoneCallback
            public void onSuccess(q41 q41Var) {
                throw null;
            }
        };
    }

    public static void b(s96 s96Var, IOnDoneCallback iOnDoneCallback, String str, fj9 fj9Var) {
        s1c.a(new iy8((Object) s96Var, (Object) iOnDoneCallback, (Object) str, (Object) fj9Var, (byte) 11));
    }

    public static void c(IOnDoneCallback iOnDoneCallback, String str, fj9 fj9Var) {
        s1c.a(new xa8((Object) iOnDoneCallback, (Object) str, (Object) fj9Var, (byte) 26));
    }

    public static void d(String str, gj9 gj9Var) {
        try {
            e(str, gj9Var);
        } catch (RemoteException e) {
            Log.e("CarApp.Dispatch", "Host unresponsive when dispatching call ".concat(str), e);
        }
    }

    public static void e(String str, gj9 gj9Var) {
        try {
            if (Log.isLoggable("CarApp", 3)) {
                Log.d("CarApp", "Dispatching call " + str + " to host");
            }
            gj9Var.call();
        } catch (SecurityException e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new ks2(jo4.x("Remote ", str, " call failed"), e2);
        }
    }

    public static void f(IOnDoneCallback iOnDoneCallback, String str, Exception exc) {
        d(str.concat(" onFailure"), new hd8(iOnDoneCallback, (Object) exc, str, (byte) 5));
    }
}
