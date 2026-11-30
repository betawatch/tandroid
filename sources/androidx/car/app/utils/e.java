package androidx.car.app.utils;

import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.IOnDoneCallback;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class e {
    public static IOnDoneCallback a() {
        final xt7 xt7Var = null;
        return new IOnDoneCallback.Stub(xt7Var) { // from class: androidx.car.app.utils.RemoteUtils$1
            final /* synthetic */ xt7 val$callback;

            @Override // androidx.car.app.IOnDoneCallback
            public void onFailure(i31 i31Var) {
                throw null;
            }

            @Override // androidx.car.app.IOnDoneCallback
            public void onSuccess(i31 i31Var) {
                throw null;
            }
        };
    }

    public static void b(c46 c46Var, IOnDoneCallback iOnDoneCallback, String str, lc9 lc9Var) {
        xtb.a(new rr8((Object) c46Var, (Object) iOnDoneCallback, (Object) str, (Object) lc9Var, (byte) 10));
    }

    public static void c(IOnDoneCallback iOnDoneCallback, String str, lc9 lc9Var) {
        xtb.a(new a88((Object) iOnDoneCallback, (Object) str, (Object) lc9Var, (byte) 22));
    }

    public static void d(String str, mc9 mc9Var) {
        try {
            e(str, mc9Var);
        } catch (RemoteException e) {
            Log.e("CarApp.Dispatch", "Host unresponsive when dispatching call ".concat(str), e);
        }
    }

    public static void e(String str, mc9 mc9Var) {
        try {
            if (Log.isLoggable("CarApp", 3)) {
                Log.d("CarApp", "Dispatching call " + str + " to host");
            }
            mc9Var.call();
        } catch (SecurityException e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new iq2(me4.y("Remote ", str, " call failed"), e2);
        }
    }

    public static void f(IOnDoneCallback iOnDoneCallback, String str, Exception exc) {
        d(str.concat(" onFailure"), new n68(iOnDoneCallback, (Object) exc, str, (byte) 5));
    }
}
