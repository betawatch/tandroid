package androidx.car.app.utils;

import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.IOnDoneCallback;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class e {
    public static IOnDoneCallback a() {
        final a28 a28Var = null;
        return new IOnDoneCallback.Stub(a28Var) { // from class: androidx.car.app.utils.RemoteUtils$1
            final /* synthetic */ a28 val$callback;

            @Override // androidx.car.app.IOnDoneCallback
            public void onFailure(n41 n41Var) {
                throw null;
            }

            @Override // androidx.car.app.IOnDoneCallback
            public void onSuccess(n41 n41Var) {
                throw null;
            }
        };
    }

    public static void b(ea6 ea6Var, IOnDoneCallback iOnDoneCallback, String str, al9 al9Var) {
        c4c.a(new zz8((Object) ea6Var, (Object) iOnDoneCallback, (Object) str, (Object) al9Var, (byte) 9));
    }

    public static void c(IOnDoneCallback iOnDoneCallback, String str, al9 al9Var) {
        c4c.a(new za9(iOnDoneCallback, str, al9Var, (byte) 2));
    }

    public static void d(String str, bl9 bl9Var) {
        try {
            e(str, bl9Var);
        } catch (RemoteException e) {
            Log.e("CarApp.Dispatch", "Host unresponsive when dispatching call ".concat(str), e);
        }
    }

    public static void e(String str, bl9 bl9Var) {
        try {
            if (Log.isLoggable("CarApp", 3)) {
                Log.d("CarApp", "Dispatching call " + str + " to host");
            }
            bl9Var.call();
        } catch (SecurityException e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new is2(ho4.x("Remote ", str, " call failed"), e2);
        }
    }

    public static void f(IOnDoneCallback iOnDoneCallback, String str, Exception exc) {
        d(str.concat(" onFailure"), new ve8(iOnDoneCallback, (Object) exc, str, (byte) 5));
    }
}
