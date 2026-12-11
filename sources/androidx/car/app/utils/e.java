package androidx.car.app.utils;

import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.IOnDoneCallback;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class e {
    public static IOnDoneCallback a() {
        final iz7 iz7Var = null;
        return new IOnDoneCallback.Stub(iz7Var) { // from class: androidx.car.app.utils.RemoteUtils$1
            final /* synthetic */ iz7 val$callback;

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

    public static void b(r86 r86Var, IOnDoneCallback iOnDoneCallback, String str, xh9 xh9Var) {
        qzb.a(new ex8((Object) r86Var, (Object) iOnDoneCallback, (Object) str, (Object) xh9Var, (byte) 10));
    }

    public static void c(IOnDoneCallback iOnDoneCallback, String str, xh9 xh9Var) {
        qzb.a(new p98((Object) iOnDoneCallback, (Object) str, (Object) xh9Var, (byte) 24));
    }

    public static void d(String str, yh9 yh9Var) {
        try {
            e(str, yh9Var);
        } catch (RemoteException e) {
            Log.e("CarApp.Dispatch", "Host unresponsive when dispatching call ".concat(str), e);
        }
    }

    public static void e(String str, yh9 yh9Var) {
        try {
            if (Log.isLoggable("CarApp", 3)) {
                Log.d("CarApp", "Dispatching call " + str + " to host");
            }
            yh9Var.call();
        } catch (SecurityException e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new yr2(ah4.y("Remote ", str, " call failed"), e2);
        }
    }

    public static void f(IOnDoneCallback iOnDoneCallback, String str, Exception exc) {
        d(str.concat(" onFailure"), new zb8(iOnDoneCallback, (Object) exc, str, (byte) 5));
    }
}
