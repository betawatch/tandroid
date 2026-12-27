package androidx.car.app.utils;

import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.IOnDoneCallback;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class e {
    public static IOnDoneCallback a() {
        final h88 h88Var = null;
        return new IOnDoneCallback.Stub(h88Var) { // from class: androidx.car.app.utils.RemoteUtils$1
            final /* synthetic */ h88 val$callback;

            @Override // androidx.car.app.IOnDoneCallback
            public void onFailure(b61 b61Var) {
                throw null;
            }

            @Override // androidx.car.app.IOnDoneCallback
            public void onSuccess(b61 b61Var) {
                throw null;
            }
        };
    }

    public static void b(xf6 xf6Var, IOnDoneCallback iOnDoneCallback, String str, nr9 nr9Var) {
        dvd.a(new l69((Object) xf6Var, (Object) iOnDoneCallback, (Object) str, (Object) nr9Var, (byte) 10));
    }

    public static void c(IOnDoneCallback iOnDoneCallback, String str, nr9 nr9Var) {
        dvd.a(new zc9(iOnDoneCallback, str, nr9Var, (byte) 4));
    }

    public static void d(String str, or9 or9Var) {
        try {
            e(str, or9Var);
        } catch (RemoteException e) {
            Log.e("CarApp.Dispatch", "Host unresponsive when dispatching call ".concat(str), e);
        }
    }

    public static void e(String str, or9 or9Var) {
        try {
            if (Log.isLoggable("CarApp", 3)) {
                Log.d("CarApp", "Dispatching call " + str + " to host");
            }
            or9Var.call();
        } catch (SecurityException e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new ku2(qz6.n("Remote ", str, " call failed"), e2);
        }
    }

    public static void f(IOnDoneCallback iOnDoneCallback, String str, Exception exc) {
        d(str.concat(" onFailure"), new fl8(iOnDoneCallback, (Object) exc, str, (byte) 5));
    }
}
