package androidx.car.app.utils;

import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.IOnDoneCallback;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class e {
    public static IOnDoneCallback a() {
        final k08 k08Var = null;
        return new IOnDoneCallback.Stub(k08Var) { // from class: androidx.car.app.utils.RemoteUtils$1
            final /* synthetic */ k08 val$callback;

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

    public static void b(p96 p96Var, IOnDoneCallback iOnDoneCallback, String str, cj9 cj9Var) {
        o1c.a(new fy8((Object) p96Var, (Object) iOnDoneCallback, (Object) str, (Object) cj9Var, (byte) 11));
    }

    public static void c(IOnDoneCallback iOnDoneCallback, String str, cj9 cj9Var) {
        o1c.a(new ua8((Object) iOnDoneCallback, (Object) str, (Object) cj9Var, (byte) 26));
    }

    public static void d(String str, dj9 dj9Var) {
        try {
            e(str, dj9Var);
        } catch (RemoteException e) {
            Log.e("CarApp.Dispatch", "Host unresponsive when dispatching call ".concat(str), e);
        }
    }

    public static void e(String str, dj9 dj9Var) {
        try {
            if (Log.isLoggable("CarApp", 3)) {
                Log.d("CarApp", "Dispatching call " + str + " to host");
            }
            dj9Var.call();
        } catch (SecurityException e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new ks2(io4.x("Remote ", str, " call failed"), e2);
        }
    }

    public static void f(IOnDoneCallback iOnDoneCallback, String str, Exception exc) {
        d(str.concat(" onFailure"), new ed8(iOnDoneCallback, (Object) exc, str, (byte) 5));
    }
}
