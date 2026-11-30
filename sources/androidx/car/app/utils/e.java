package androidx.car.app.utils;

import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.IOnDoneCallback;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class e {
    public static IOnDoneCallback a() {
        final fv7 fv7Var = null;
        return new IOnDoneCallback.Stub(fv7Var) { // from class: androidx.car.app.utils.RemoteUtils$1
            final /* synthetic */ fv7 val$callback;

            @Override // androidx.car.app.IOnDoneCallback
            public void onFailure(i31 i31Var) {
                throw null;
            }

            @Override // androidx.car.app.IOnDoneCallback
            public void onSuccess(i31 i31Var) {
                throw null;
            }
        };
    }

    public static void b(f56 f56Var, IOnDoneCallback iOnDoneCallback, String str, sd9 sd9Var) {
        evb.a(new at8((Object) f56Var, (Object) iOnDoneCallback, (Object) str, (Object) sd9Var, (byte) 10));
    }

    public static void c(IOnDoneCallback iOnDoneCallback, String str, sd9 sd9Var) {
        evb.a(new h98((Object) iOnDoneCallback, (Object) str, (Object) sd9Var, (byte) 22));
    }

    public static void d(String str, td9 td9Var) {
        try {
            e(str, td9Var);
        } catch (RemoteException e) {
            Log.e("CarApp.Dispatch", "Host unresponsive when dispatching call ".concat(str), e);
        }
    }

    public static void e(String str, td9 td9Var) {
        try {
            if (Log.isLoggable("CarApp", 3)) {
                Log.d("CarApp", "Dispatching call " + str + " to host");
            }
            td9Var.call();
        } catch (SecurityException e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new jq2(uv6.o("Remote ", str, " call failed"), e2);
        }
    }

    public static void f(IOnDoneCallback iOnDoneCallback, String str, Exception exc) {
        d(str.concat(" onFailure"), new u78(iOnDoneCallback, (Object) exc, str, (byte) 5));
    }
}
