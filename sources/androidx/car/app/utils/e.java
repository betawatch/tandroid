package androidx.car.app.utils;

import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.IOnDoneCallback;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class e {
    public static IOnDoneCallback a() {
        final jw7 jw7Var = null;
        return new IOnDoneCallback.Stub(jw7Var) { // from class: androidx.car.app.utils.RemoteUtils$1
            final /* synthetic */ jw7 val$callback;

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

    public static void b(d66 d66Var, IOnDoneCallback iOnDoneCallback, String str, we9 we9Var) {
        jwb.a(new du8((Object) d66Var, (Object) iOnDoneCallback, (Object) str, (Object) we9Var, (byte) 10));
    }

    public static void c(IOnDoneCallback iOnDoneCallback, String str, we9 we9Var) {
        jwb.a(new pa8((Object) iOnDoneCallback, (Object) str, (Object) we9Var, (byte) 21));
    }

    public static void d(String str, xe9 xe9Var) {
        try {
            e(str, xe9Var);
        } catch (RemoteException e) {
            Log.e("CarApp.Dispatch", "Host unresponsive when dispatching call ".concat(str), e);
        }
    }

    public static void e(String str, xe9 xe9Var) {
        try {
            if (Log.isLoggable("CarApp", 3)) {
                Log.d("CarApp", "Dispatching call " + str + " to host");
            }
            xe9Var.call();
        } catch (SecurityException e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new cr2(sw6.o("Remote ", str, " call failed"), e2);
        }
    }

    public static void f(IOnDoneCallback iOnDoneCallback, String str, Exception exc) {
        d(str.concat(" onFailure"), new x88(iOnDoneCallback, (Object) exc, str, (byte) 5));
    }
}
