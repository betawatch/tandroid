package androidx.car.app.utils;

import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.IOnDoneCallback;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class e {
    public static IOnDoneCallback a() {
        final x68 x68Var = null;
        return new IOnDoneCallback.Stub(x68Var) { // from class: androidx.car.app.utils.RemoteUtils$1
            final /* synthetic */ x68 val$callback;

            @Override // androidx.car.app.IOnDoneCallback
            public void onFailure(h51 h51Var) {
                throw null;
            }

            @Override // androidx.car.app.IOnDoneCallback
            public void onSuccess(h51 h51Var) {
                throw null;
            }
        };
    }

    public static void b(we6 we6Var, IOnDoneCallback iOnDoneCallback, String str, bq9 bq9Var) {
        x9c.a(new y49((Object) we6Var, (Object) iOnDoneCallback, (Object) str, (Object) bq9Var, false, (byte) 12));
    }

    public static void c(IOnDoneCallback iOnDoneCallback, String str, bq9 bq9Var) {
        x9c.a(new yf8(iOnDoneCallback, str, bq9Var, false, (byte) 29));
    }

    public static void d(String str, cq9 cq9Var) {
        try {
            e(str, cq9Var);
        } catch (RemoteException e) {
            Log.e("CarApp.Dispatch", "Host unresponsive when dispatching call ".concat(str), e);
        }
    }

    public static void e(String str, cq9 cq9Var) {
        try {
            if (Log.isLoggable("CarApp", 3)) {
                Log.d("CarApp", "Dispatching call " + str + " to host");
            }
            cq9Var.call();
        } catch (SecurityException e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new pt2(ny6.m("Remote ", str, " call failed"), e2);
        }
    }

    public static void f(IOnDoneCallback iOnDoneCallback, String str, Exception exc) {
        d(str.concat(" onFailure"), new xj8(iOnDoneCallback, (Object) exc, str, (byte) 5));
    }
}
