package androidx.car.app.utils;

import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.IOnDoneCallback;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class e {
    public static IOnDoneCallback a() {
        final qy7 qy7Var = null;
        return new IOnDoneCallback.Stub(qy7Var) { // from class: androidx.car.app.utils.RemoteUtils$1
            final /* synthetic */ qy7 val$callback;

            @Override // androidx.car.app.IOnDoneCallback
            public void onFailure(l41 l41Var) {
                throw null;
            }

            @Override // androidx.car.app.IOnDoneCallback
            public void onSuccess(l41 l41Var) {
                throw null;
            }
        };
    }

    public static void b(m76 m76Var, IOnDoneCallback iOnDoneCallback, String str, dh9 dh9Var) {
        bzb.a(new iw8((Object) m76Var, (Object) iOnDoneCallback, (Object) str, (Object) dh9Var, (byte) 10));
    }

    public static void c(IOnDoneCallback iOnDoneCallback, String str, dh9 dh9Var) {
        bzb.a(new ic8((Object) iOnDoneCallback, (Object) str, (Object) dh9Var, (byte) 23));
    }

    public static void d(String str, eh9 eh9Var) {
        try {
            e(str, eh9Var);
        } catch (RemoteException e) {
            Log.e("CarApp.Dispatch", "Host unresponsive when dispatching call ".concat(str), e);
        }
    }

    public static void e(String str, eh9 eh9Var) {
        try {
            if (Log.isLoggable("CarApp", 3)) {
                Log.d("CarApp", "Dispatching call " + str + " to host");
            }
            eh9Var.call();
        } catch (SecurityException e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new ur2(xg4.y("Remote ", str, " call failed"), e2);
        }
    }

    public static void f(IOnDoneCallback iOnDoneCallback, String str, Exception exc) {
        d(str.concat(" onFailure"), new db8(iOnDoneCallback, (Object) exc, str, (byte) 5));
    }
}
