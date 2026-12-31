package androidx.car.app.utils;

import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.IOnDoneCallback;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class e {
    public static IOnDoneCallback a() {
        final ay7 ay7Var = null;
        return new IOnDoneCallback.Stub(ay7Var) { // from class: androidx.car.app.utils.RemoteUtils$1
            final /* synthetic */ ay7 val$callback;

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

    public static void b(o66 o66Var, IOnDoneCallback iOnDoneCallback, String str, qe9 qe9Var) {
        cye.a(new pu8((Object) o66Var, (Object) iOnDoneCallback, (Object) str, (Object) qe9Var, (byte) 11));
    }

    public static void c(IOnDoneCallback iOnDoneCallback, String str, qe9 qe9Var) {
        cye.a(new yy8(iOnDoneCallback, str, qe9Var, (byte) 6));
    }

    public static void d(String str, re9 re9Var) {
        try {
            e(str, re9Var);
        } catch (RemoteException e) {
            Log.e("CarApp.Dispatch", "Host unresponsive when dispatching call ".concat(str), e);
        }
    }

    public static void e(String str, re9 re9Var) {
        try {
            if (Log.isLoggable("CarApp", 3)) {
                Log.d("CarApp", "Dispatching call " + str + " to host");
            }
            re9Var.call();
        } catch (SecurityException e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new gq2(zo6.o("Remote ", str, " call failed"), e2);
        }
    }

    public static void f(IOnDoneCallback iOnDoneCallback, String str, Exception exc) {
        d(str.concat(" onFailure"), new da8(iOnDoneCallback, (Object) exc, str, (byte) 5));
    }
}
