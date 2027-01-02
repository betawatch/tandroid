package androidx.car.app.utils;

import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.IOnDoneCallback;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class e {
    public static IOnDoneCallback a() {
        final kv7 kv7Var = null;
        return new IOnDoneCallback.Stub(kv7Var) { // from class: androidx.car.app.utils.RemoteUtils$1
            final /* synthetic */ kv7 val$callback;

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

    public static void b(j46 j46Var, IOnDoneCallback iOnDoneCallback, String str, xa9 xa9Var) {
        gye.a(new mr8((Object) j46Var, (Object) iOnDoneCallback, (Object) str, (Object) xa9Var, (byte) 11));
    }

    public static void c(IOnDoneCallback iOnDoneCallback, String str, xa9 xa9Var) {
        gye.a(new qv8(iOnDoneCallback, str, xa9Var, (byte) 6));
    }

    public static void d(String str, ya9 ya9Var) {
        try {
            e(str, ya9Var);
        } catch (RemoteException e) {
            Log.e("CarApp.Dispatch", "Host unresponsive when dispatching call ".concat(str), e);
        }
    }

    public static void e(String str, ya9 ya9Var) {
        try {
            if (Log.isLoggable("CarApp", 3)) {
                Log.d("CarApp", "Dispatching call " + str + " to host");
            }
            ya9Var.call();
        } catch (SecurityException e) {
            throw e;
        } catch (RuntimeException e2) {
            throw new kp2(tm6.p("Remote ", str, " call failed"), e2);
        }
    }

    public static void f(IOnDoneCallback iOnDoneCallback, String str, Exception exc) {
        d(str.concat(" onFailure"), new k78(iOnDoneCallback, (Object) exc, str, (byte) 5));
    }
}
