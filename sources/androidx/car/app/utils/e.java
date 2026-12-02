package androidx.car.app.utils;

import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.IOnDoneCallback;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class e {
    public static IOnDoneCallback a() {
        final ax7 ax7Var = null;
        return new IOnDoneCallback.Stub(ax7Var) { // from class: androidx.car.app.utils.RemoteUtils$1
            final /* synthetic */ ax7 val$callback;

            @Override // androidx.car.app.IOnDoneCallback
            public void onFailure(f41 f41Var) {
                throw null;
            }

            @Override // androidx.car.app.IOnDoneCallback
            public void onSuccess(f41 f41Var) {
                throw null;
            }
        };
    }

    public static void b(x66 x66Var, IOnDoneCallback iOnDoneCallback, String str, nf9 nf9Var) {
        exb.a(new vu8((Object) x66Var, (Object) iOnDoneCallback, (Object) str, (Object) nf9Var, (byte) 10));
    }

    public static void c(IOnDoneCallback iOnDoneCallback, String str, nf9 nf9Var) {
        exb.a(new bb8((Object) iOnDoneCallback, (Object) str, (Object) nf9Var, (byte) 22));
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
            throw new pr2(jg4.y("Remote ", str, " call failed"), e2);
        }
    }

    public static void f(IOnDoneCallback iOnDoneCallback, String str, Exception exc) {
        d(str.concat(" onFailure"), new o98(iOnDoneCallback, (Object) exc, str, (byte) 5));
    }
}
