package androidx.car.app.utils;

import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.IOnDoneCallback;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class e {
    public static IOnDoneCallback a() {
        final jy7 jy7Var = null;
        return new IOnDoneCallback.Stub(jy7Var) { // from class: androidx.car.app.utils.RemoteUtils$1
            final /* synthetic */ jy7 val$callback;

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

    public static void b(h76 h76Var, IOnDoneCallback iOnDoneCallback, String str, sg9 sg9Var) {
        uyb.a(new bw8((Object) h76Var, (Object) iOnDoneCallback, (Object) str, (Object) sg9Var, (byte) 10));
    }

    public static void c(IOnDoneCallback iOnDoneCallback, String str, sg9 sg9Var) {
        uyb.a(new bc8((Object) iOnDoneCallback, (Object) str, (Object) sg9Var, (byte) 23));
    }

    public static void d(String str, tg9 tg9Var) {
        try {
            e(str, tg9Var);
        } catch (RemoteException e) {
            Log.e("CarApp.Dispatch", "Host unresponsive when dispatching call ".concat(str), e);
        }
    }

    public static void e(String str, tg9 tg9Var) {
        try {
            if (Log.isLoggable("CarApp", 3)) {
                Log.d("CarApp", "Dispatching call " + str + " to host");
            }
            tg9Var.call();
        } catch (SecurityException e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new qr2(wx6.o("Remote ", str, " call failed"), e2);
        }
    }

    public static void f(IOnDoneCallback iOnDoneCallback, String str, Exception exc) {
        d(str.concat(" onFailure"), new wa8(iOnDoneCallback, (Object) exc, str, (byte) 5));
    }
}
