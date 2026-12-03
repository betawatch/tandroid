package androidx.car.app.utils;

import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.IOnDoneCallback;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class e {
    public static IOnDoneCallback a() {
        final zw7 zw7Var = null;
        return new IOnDoneCallback.Stub(zw7Var) { // from class: androidx.car.app.utils.RemoteUtils$1
            final /* synthetic */ zw7 val$callback;

            @Override // androidx.car.app.IOnDoneCallback
            public void onFailure(f41 f41Var) {
                throw null;
            }

            @Override // androidx.car.app.IOnDoneCallback
            public void onSuccess(f41 f41Var) {
                throw null;
            }
        };
    }

    public static void b(w66 w66Var, IOnDoneCallback iOnDoneCallback, String str, mf9 mf9Var) {
        dxb.a(new uu8((Object) w66Var, (Object) iOnDoneCallback, (Object) str, (Object) mf9Var, (byte) 10));
    }

    public static void c(IOnDoneCallback iOnDoneCallback, String str, mf9 mf9Var) {
        dxb.a(new ab8((Object) iOnDoneCallback, (Object) str, (Object) mf9Var, (byte) 22));
    }

    public static void d(String str, nf9 nf9Var) {
        try {
            e(str, nf9Var);
        } catch (RemoteException e) {
            Log.e("CarApp.Dispatch", "Host unresponsive when dispatching call ".concat(str), e);
        }
    }

    public static void e(String str, nf9 nf9Var) {
        try {
            if (Log.isLoggable("CarApp", 3)) {
                Log.d("CarApp", "Dispatching call " + str + " to host");
            }
            nf9Var.call();
        } catch (SecurityException e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new pr2(ig4.y("Remote ", str, " call failed"), e2);
        }
    }

    public static void f(IOnDoneCallback iOnDoneCallback, String str, Exception exc) {
        d(str.concat(" onFailure"), new n98(iOnDoneCallback, (Object) exc, str, (byte) 5));
    }
}
