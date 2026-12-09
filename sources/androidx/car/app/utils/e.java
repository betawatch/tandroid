package androidx.car.app.utils;

import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.IOnDoneCallback;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class e {
    public static IOnDoneCallback a() {
        final vz7 vz7Var = null;
        return new IOnDoneCallback.Stub(vz7Var) { // from class: androidx.car.app.utils.RemoteUtils$1
            final /* synthetic */ vz7 val$callback;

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

    public static void b(t86 t86Var, IOnDoneCallback iOnDoneCallback, String str, gi9 gi9Var) {
        vzb.a(new nx8((Object) t86Var, (Object) iOnDoneCallback, (Object) str, (Object) gi9Var, (byte) 10));
    }

    public static void c(IOnDoneCallback iOnDoneCallback, String str, gi9 gi9Var) {
        vzb.a(new wd8((Object) iOnDoneCallback, (Object) str, (Object) gi9Var, (byte) 22));
    }

    public static void d(String str, hi9 hi9Var) {
        try {
            e(str, hi9Var);
        } catch (RemoteException e) {
            Log.e("CarApp.Dispatch", "Host unresponsive when dispatching call ".concat(str), e);
        }
    }

    public static void e(String str, hi9 hi9Var) {
        try {
            if (Log.isLoggable("CarApp", 3)) {
                Log.d("CarApp", "Dispatching call " + str + " to host");
            }
            hi9Var.call();
        } catch (SecurityException e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new zr2(bh4.y("Remote ", str, " call failed"), e2);
        }
    }

    public static void f(IOnDoneCallback iOnDoneCallback, String str, Exception exc) {
        d(str.concat(" onFailure"), new ic8(iOnDoneCallback, (Object) exc, str, (byte) 5));
    }
}
