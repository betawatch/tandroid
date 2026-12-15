package androidx.car.app.utils;

import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.IOnDoneCallback;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class e {
    public static IOnDoneCallback a() {
        final h08 h08Var = null;
        return new IOnDoneCallback.Stub(h08Var) { // from class: androidx.car.app.utils.RemoteUtils$1
            final /* synthetic */ h08 val$callback;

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

    public static void b(n96 n96Var, IOnDoneCallback iOnDoneCallback, String str, zi9 zi9Var) {
        h1c.a(new cy8((Object) n96Var, (Object) iOnDoneCallback, (Object) str, (Object) zi9Var, (byte) 11));
    }

    public static void c(IOnDoneCallback iOnDoneCallback, String str, zi9 zi9Var) {
        h1c.a(new ra8((Object) iOnDoneCallback, (Object) str, (Object) zi9Var, (byte) 26));
    }

    public static void d(String str, aj9 aj9Var) {
        try {
            e(str, aj9Var);
        } catch (RemoteException e) {
            Log.e("CarApp.Dispatch", "Host unresponsive when dispatching call ".concat(str), e);
        }
    }

    public static void e(String str, aj9 aj9Var) {
        try {
            if (Log.isLoggable("CarApp", 3)) {
                Log.d("CarApp", "Dispatching call " + str + " to host");
            }
            aj9Var.call();
        } catch (SecurityException e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new ks2(go4.x("Remote ", str, " call failed"), e2);
        }
    }

    public static void f(IOnDoneCallback iOnDoneCallback, String str, Exception exc) {
        d(str.concat(" onFailure"), new bd8(iOnDoneCallback, (Object) exc, str, (byte) 5));
    }
}
