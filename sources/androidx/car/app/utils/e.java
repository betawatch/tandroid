package androidx.car.app.utils;

import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.IOnDoneCallback;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class e {
    public static IOnDoneCallback a() {
        final ax7 ax7Var = null;
        return new IOnDoneCallback.Stub(ax7Var) { // from class: androidx.car.app.utils.RemoteUtils$1
            final /* synthetic */ ax7 val$callback;

            @Override // androidx.car.app.IOnDoneCallback
            public void onFailure(g41 g41Var) {
                throw null;
            }

            @Override // androidx.car.app.IOnDoneCallback
            public void onSuccess(g41 g41Var) {
                throw null;
            }
        };
    }

    public static void b(y66 y66Var, IOnDoneCallback iOnDoneCallback, String str, nf9 nf9Var) {
        dxb.a(new uu8((Object) y66Var, (Object) iOnDoneCallback, (Object) str, (Object) nf9Var, (byte) 10));
    }

    public static void c(IOnDoneCallback iOnDoneCallback, String str, nf9 nf9Var) {
        dxb.a(new bb8((Object) iOnDoneCallback, (Object) str, (Object) nf9Var, (byte) 22));
    }

    public static void d(String str, of9 of9Var) {
        try {
            e(str, of9Var);
        } catch (RemoteException e) {
            Log.e("CarApp.Dispatch", "Host unresponsive when dispatching call ".concat(str), e);
        }
    }

    public static void e(String str, of9 of9Var) {
        try {
            if (Log.isLoggable("CarApp", 3)) {
                Log.d("CarApp", "Dispatching call " + str + " to host");
            }
            of9Var.call();
        } catch (SecurityException e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new qr2(en4.x("Remote ", str, " call failed"), e2);
        }
    }

    public static void f(IOnDoneCallback iOnDoneCallback, String str, Exception exc) {
        d(str.concat(" onFailure"), new o98(iOnDoneCallback, (Object) exc, str, (byte) 5));
    }
}
