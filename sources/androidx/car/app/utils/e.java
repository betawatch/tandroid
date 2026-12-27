package androidx.car.app.utils;

import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.IOnDoneCallback;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class e {
    public static IOnDoneCallback a() {
        final k78 k78Var = null;
        return new IOnDoneCallback.Stub(k78Var) { // from class: androidx.car.app.utils.RemoteUtils$1
            final /* synthetic */ k78 val$callback;

            @Override // androidx.car.app.IOnDoneCallback
            public void onFailure(a61 a61Var) {
                throw null;
            }

            @Override // androidx.car.app.IOnDoneCallback
            public void onSuccess(a61 a61Var) {
                throw null;
            }
        };
    }

    public static void b(vf6 vf6Var, IOnDoneCallback iOnDoneCallback, String str, oq9 oq9Var) {
        ttd.a(new m59((Object) vf6Var, (Object) iOnDoneCallback, (Object) str, (Object) oq9Var, (byte) 10));
    }

    public static void c(IOnDoneCallback iOnDoneCallback, String str, oq9 oq9Var) {
        ttd.a(new dg9((Object) iOnDoneCallback, (Object) str, (Object) oq9Var, (byte) 3));
    }

    public static void d(String str, pq9 pq9Var) {
        try {
            e(str, pq9Var);
        } catch (RemoteException e) {
            Log.e("CarApp.Dispatch", "Host unresponsive when dispatching call ".concat(str), e);
        }
    }

    public static void e(String str, pq9 pq9Var) {
        try {
            if (Log.isLoggable("CarApp", 3)) {
                Log.d("CarApp", "Dispatching call " + str + " to host");
            }
            pq9Var.call();
        } catch (SecurityException e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new ju2(cz6.n("Remote ", str, " call failed"), e2);
        }
    }

    public static void f(IOnDoneCallback iOnDoneCallback, String str, Exception exc) {
        d(str.concat(" onFailure"), new ek8(iOnDoneCallback, (Object) exc, str, (byte) 5));
    }
}
