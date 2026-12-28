package androidx.car.app.utils;

import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.IOnDoneCallback;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class e {
    public static IOnDoneCallback a() {
        final r08 r08Var = null;
        return new IOnDoneCallback.Stub(r08Var) { // from class: androidx.car.app.utils.RemoteUtils$1
            final /* synthetic */ r08 val$callback;

            @Override // androidx.car.app.IOnDoneCallback
            public void onFailure(y41 y41Var) {
                throw null;
            }

            @Override // androidx.car.app.IOnDoneCallback
            public void onSuccess(y41 y41Var) {
                throw null;
            }
        };
    }

    public static void b(v96 v96Var, IOnDoneCallback iOnDoneCallback, String str, ii9 ii9Var) {
        ime.a(new xx8((Object) v96Var, (Object) iOnDoneCallback, (Object) str, (Object) ii9Var, (byte) 10));
    }

    public static void c(IOnDoneCallback iOnDoneCallback, String str, ii9 ii9Var) {
        ime.a(new d89((Object) iOnDoneCallback, (Object) str, (Object) ii9Var, (byte) 3));
    }

    public static void d(String str, ji9 ji9Var) {
        try {
            e(str, ji9Var);
        } catch (RemoteException e) {
            Log.e("CarApp.Dispatch", "Host unresponsive when dispatching call ".concat(str), e);
        }
    }

    public static void e(String str, ji9 ji9Var) {
        try {
            if (Log.isLoggable("CarApp", 3)) {
                Log.d("CarApp", "Dispatching call " + str + " to host");
            }
            ji9Var.call();
        } catch (SecurityException e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new vr2(ss6.o("Remote ", str, " call failed"), e2);
        }
    }

    public static void f(IOnDoneCallback iOnDoneCallback, String str, Exception exc) {
        d(str.concat(" onFailure"), new bd8(iOnDoneCallback, (Object) exc, str, (byte) 5));
    }
}
