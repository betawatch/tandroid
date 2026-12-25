package androidx.car.app.utils;

import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.IOnDoneCallback;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class e {
    public static IOnDoneCallback a() {
        final p78 p78Var = null;
        return new IOnDoneCallback.Stub(p78Var) { // from class: androidx.car.app.utils.RemoteUtils$1
            final /* synthetic */ p78 val$callback;

            @Override // androidx.car.app.IOnDoneCallback
            public void onFailure(f61 f61Var) {
                throw null;
            }

            @Override // androidx.car.app.IOnDoneCallback
            public void onSuccess(f61 f61Var) {
                throw null;
            }
        };
    }

    public static void b(cg6 cg6Var, IOnDoneCallback iOnDoneCallback, String str, tq9 tq9Var) {
        rac.a(new r59((Object) cg6Var, (Object) iOnDoneCallback, (Object) str, (Object) tq9Var, (byte) 10));
    }

    public static void c(IOnDoneCallback iOnDoneCallback, String str, tq9 tq9Var) {
        rac.a(new ig9((Object) iOnDoneCallback, (Object) str, (Object) tq9Var, (byte) 3));
    }

    public static void d(String str, uq9 uq9Var) {
        try {
            e(str, uq9Var);
        } catch (RemoteException e) {
            Log.e("CarApp.Dispatch", "Host unresponsive when dispatching call ".concat(str), e);
        }
    }

    public static void e(String str, uq9 uq9Var) {
        try {
            if (Log.isLoggable("CarApp", 3)) {
                Log.d("CarApp", "Dispatching call " + str + " to host");
            }
            uq9Var.call();
        } catch (SecurityException e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new qu2(jz6.n("Remote ", str, " call failed"), e2);
        }
    }

    public static void f(IOnDoneCallback iOnDoneCallback, String str, Exception exc) {
        d(str.concat(" onFailure"), new jk8(iOnDoneCallback, (Object) exc, str, (byte) 5));
    }
}
