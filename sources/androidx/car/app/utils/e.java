package androidx.car.app.utils;

import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.IOnDoneCallback;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class e {
    public static IOnDoneCallback a() {
        final m88 m88Var = null;
        return new IOnDoneCallback.Stub(m88Var) { // from class: androidx.car.app.utils.RemoteUtils$1
            final /* synthetic */ m88 val$callback;

            @Override // androidx.car.app.IOnDoneCallback
            public void onFailure(h61 h61Var) {
                throw null;
            }

            @Override // androidx.car.app.IOnDoneCallback
            public void onSuccess(h61 h61Var) {
                throw null;
            }
        };
    }

    public static void b(fg6 fg6Var, IOnDoneCallback iOnDoneCallback, String str, tr9 tr9Var) {
        zbc.a(new q69((Object) fg6Var, (Object) iOnDoneCallback, (Object) str, (Object) tr9Var, (byte) 10));
    }

    public static void c(IOnDoneCallback iOnDoneCallback, String str, tr9 tr9Var) {
        zbc.a(new dd9(iOnDoneCallback, str, tr9Var, (byte) 4));
    }

    public static void d(String str, ur9 ur9Var) {
        try {
            e(str, ur9Var);
        } catch (RemoteException e) {
            Log.e("CarApp.Dispatch", "Host unresponsive when dispatching call ".concat(str), e);
        }
    }

    public static void e(String str, ur9 ur9Var) {
        try {
            if (Log.isLoggable("CarApp", 3)) {
                Log.d("CarApp", "Dispatching call " + str + " to host");
            }
            ur9Var.call();
        } catch (SecurityException e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new su2(yz6.m("Remote ", str, " call failed"), e2);
        }
    }

    public static void f(IOnDoneCallback iOnDoneCallback, String str, Exception exc) {
        d(str.concat(" onFailure"), new kl8(iOnDoneCallback, (Object) exc, str, (byte) 5));
    }
}
