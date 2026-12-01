package androidx.car.app.utils;

import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.IOnDoneCallback;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class e {
    public static IOnDoneCallback a() {
        final kw7 kw7Var = null;
        return new IOnDoneCallback.Stub(kw7Var) { // from class: androidx.car.app.utils.RemoteUtils$1
            final /* synthetic */ kw7 val$callback;

            @Override // androidx.car.app.IOnDoneCallback
            public void onFailure(t31 t31Var) {
                throw null;
            }

            @Override // androidx.car.app.IOnDoneCallback
            public void onSuccess(t31 t31Var) {
                throw null;
            }
        };
    }

    public static void b(c66 c66Var, IOnDoneCallback iOnDoneCallback, String str, xe9 xe9Var) {
        lwb.a(new eu8((Object) c66Var, (Object) iOnDoneCallback, (Object) str, (Object) xe9Var, (byte) 10));
    }

    public static void c(IOnDoneCallback iOnDoneCallback, String str, xe9 xe9Var) {
        lwb.a(new la8((Object) iOnDoneCallback, (Object) str, (Object) xe9Var, (byte) 22));
    }

    public static void d(String str, ye9 ye9Var) {
        try {
            e(str, ye9Var);
        } catch (RemoteException e) {
            Log.e("CarApp.Dispatch", "Host unresponsive when dispatching call ".concat(str), e);
        }
    }

    public static void e(String str, ye9 ye9Var) {
        try {
            if (Log.isLoggable("CarApp", 3)) {
                Log.d("CarApp", "Dispatching call " + str + " to host");
            }
            ye9Var.call();
        } catch (SecurityException e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new cr2(rw6.o("Remote ", str, " call failed"), e2);
        }
    }

    public static void f(IOnDoneCallback iOnDoneCallback, String str, Exception exc) {
        d(str.concat(" onFailure"), new y88(iOnDoneCallback, (Object) exc, str, (byte) 5));
    }
}
