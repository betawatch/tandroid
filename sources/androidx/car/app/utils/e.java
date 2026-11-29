package androidx.car.app.utils;

import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.IOnDoneCallback;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class e {
    public static IOnDoneCallback a() {
        final hu7 hu7Var = null;
        return new IOnDoneCallback.Stub(hu7Var) { // from class: androidx.car.app.utils.RemoteUtils$1
            final /* synthetic */ hu7 val$callback;

            @Override // androidx.car.app.IOnDoneCallback
            public void onFailure(h41 h41Var) {
                throw null;
            }

            @Override // androidx.car.app.IOnDoneCallback
            public void onSuccess(h41 h41Var) {
                throw null;
            }
        };
    }

    public static void b(x46 x46Var, IOnDoneCallback iOnDoneCallback, String str, vc9 vc9Var) {
        jub.a(new as8((Object) x46Var, (Object) iOnDoneCallback, (Object) str, (Object) vc9Var, (byte) 9));
    }

    public static void c(IOnDoneCallback iOnDoneCallback, String str, vc9 vc9Var) {
        jub.a(new bd8(iOnDoneCallback, str, vc9Var, (byte) 17));
    }

    public static void d(String str, wc9 wc9Var) {
        try {
            e(str, wc9Var);
        } catch (RemoteException e) {
            Log.e("CarApp.Dispatch", "Host unresponsive when dispatching call ".concat(str), e);
        }
    }

    public static void e(String str, wc9 wc9Var) {
        try {
            if (Log.isLoggable("CarApp", 3)) {
                Log.d("CarApp", "Dispatching call " + str + " to host");
            }
            wc9Var.call();
        } catch (SecurityException e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new fr2(te4.y("Remote ", str, " call failed"), e2);
        }
    }

    public static void f(IOnDoneCallback iOnDoneCallback, String str, Exception exc) {
        d(str.concat(" onFailure"), new w68(iOnDoneCallback, (Object) exc, str, (byte) 5));
    }
}
