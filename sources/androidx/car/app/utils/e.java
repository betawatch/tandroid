package androidx.car.app.utils;

import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.IOnDoneCallback;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class e {
    public static IOnDoneCallback a() {
        final l08 l08Var = null;
        return new IOnDoneCallback.Stub(l08Var) { // from class: androidx.car.app.utils.RemoteUtils$1
            final /* synthetic */ l08 val$callback;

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

    public static void b(q96 q96Var, IOnDoneCallback iOnDoneCallback, String str, dj9 dj9Var) {
        q1c.a(new gy8((Object) q96Var, (Object) iOnDoneCallback, (Object) str, (Object) dj9Var, (byte) 11));
    }

    public static void c(IOnDoneCallback iOnDoneCallback, String str, dj9 dj9Var) {
        q1c.a(new va8((Object) iOnDoneCallback, (Object) str, (Object) dj9Var, (byte) 26));
    }

    public static void d(String str, ej9 ej9Var) {
        try {
            e(str, ej9Var);
        } catch (RemoteException e) {
            Log.e("CarApp.Dispatch", "Host unresponsive when dispatching call ".concat(str), e);
        }
    }

    public static void e(String str, ej9 ej9Var) {
        try {
            if (Log.isLoggable("CarApp", 3)) {
                Log.d("CarApp", "Dispatching call " + str + " to host");
            }
            ej9Var.call();
        } catch (SecurityException e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new ks2(jo4.x("Remote ", str, " call failed"), e2);
        }
    }

    public static void f(IOnDoneCallback iOnDoneCallback, String str, Exception exc) {
        d(str.concat(" onFailure"), new fd8(iOnDoneCallback, (Object) exc, str, (byte) 5));
    }
}
