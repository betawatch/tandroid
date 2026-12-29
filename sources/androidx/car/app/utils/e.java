package androidx.car.app.utils;

import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.IOnDoneCallback;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class e {
    public static IOnDoneCallback a() {
        final i28 i28Var = null;
        return new IOnDoneCallback.Stub(i28Var) { // from class: androidx.car.app.utils.RemoteUtils$1
            final /* synthetic */ i28 val$callback;

            @Override // androidx.car.app.IOnDoneCallback
            public void onFailure(z41 z41Var) {
                throw null;
            }

            @Override // androidx.car.app.IOnDoneCallback
            public void onSuccess(z41 z41Var) {
                throw null;
            }
        };
    }

    public static void b(z96 z96Var, IOnDoneCallback iOnDoneCallback, String str, ak9 ak9Var) {
        gpe.a(new pz8((Object) z96Var, (Object) iOnDoneCallback, (Object) str, (Object) ak9Var, (byte) 11));
    }

    public static void c(IOnDoneCallback iOnDoneCallback, String str, ak9 ak9Var) {
        gpe.a(new e49(iOnDoneCallback, str, ak9Var, (byte) 6));
    }

    public static void d(String str, bk9 bk9Var) {
        try {
            e(str, bk9Var);
        } catch (RemoteException e) {
            Log.e("CarApp.Dispatch", "Host unresponsive when dispatching call ".concat(str), e);
        }
    }

    public static void e(String str, bk9 bk9Var) {
        try {
            if (Log.isLoggable("CarApp", 3)) {
                Log.d("CarApp", "Dispatching call " + str + " to host");
            }
            bk9Var.call();
        } catch (SecurityException e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new wr2(zt6.o("Remote ", str, " call failed"), e2);
        }
    }

    public static void f(IOnDoneCallback iOnDoneCallback, String str, Exception exc) {
        d(str.concat(" onFailure"), new ue8(iOnDoneCallback, (Object) exc, str, (byte) 5));
    }
}
