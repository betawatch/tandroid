// default package

import android.os.Bundle;
import android.util.Log;
import android.view.WindowManager;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.google.firebase.pnv.internal.FirebasePhoneNumberVerificationRegistrar;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import java.io.IOException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class qj4 implements OnFailureListener, zr2, toa, uoa, fv4, pv4, fw4, Continuation, js7, nn5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ qj4(eq eqVar) {
        this.a = (byte) 23;
    }

    public static /* synthetic */ void f(int i, String str) {
        throw new IllegalArgumentException(str + i);
    }

    public static /* synthetic */ void g(Object obj, Object obj2) {
        throw new iib("Fragment " + obj + obj2);
    }

    public static /* synthetic */ void h(Object obj, Object obj2, String str) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static /* synthetic */ void i(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void k(String str) {
        throw new RuntimeException(str);
    }

    public static /* synthetic */ void l(String str, int i, Object obj, int i2) {
        throw new IndexOutOfBoundsException(str + i + obj + i2);
    }

    public static /* synthetic */ void m(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException(str + obj + obj2 + obj3 + obj4);
    }

    @Override // fv4
    public final boolean a(lq6 lq6Var) {
        byte b = this.a;
        return false;
    }

    @Override // uoa
    public final void b(Object obj, float f) {
        an4 an4Var = (an4) obj;
        switch (this.a) {
            case 9:
                WindowManager.LayoutParams layoutParams = an4Var.f;
                an4Var.E = f;
                layoutParams.x = (int) f;
                an4Var.v();
                break;
            default:
                WindowManager.LayoutParams layoutParams2 = an4Var.f;
                an4Var.F = f;
                layoutParams2.y = (int) f;
                an4Var.v();
                break;
        }
    }

    @Override // zr2
    public final Object b0(hn2 hn2Var) {
        xj4 lambda$getComponents$0;
        ek4 components$lambda$0;
        lk4 components$lambda$02;
        ok4 components$lambda$1;
        switch (this.a) {
            case 1:
                lambda$getComponents$0 = FirebaseInstallationsRegistrar.lambda$getComponents$0(hn2Var);
                return lambda$getComponents$0;
            case 2:
            case 4:
            default:
                components$lambda$1 = FirebaseSessionsRegistrar.getComponents$lambda$1(hn2Var);
                return components$lambda$1;
            case 3:
                components$lambda$0 = FirebasePhoneNumberVerificationRegistrar.getComponents$lambda$0(hn2Var);
                return components$lambda$0;
            case 5:
                components$lambda$02 = FirebaseSessionsRegistrar.getComponents$lambda$0(hn2Var);
                return components$lambda$02;
        }
    }

    @Override // js7
    public final String c(int i) {
        switch (this.a) {
        }
        return String.format("%02d", Integer.valueOf(i));
    }

    @Override // pv4
    public final void d(Object obj, nv4 nv4Var, int[] iArr) {
        cv4.d((cv4) obj, nv4Var);
    }

    @Override // nn5
    public final boolean e(int i, int i2, int i3, int i4, int i5) {
        switch (this.a) {
            case 27:
                return false;
            default:
                return i != 2 ? !(i2 == 65 && i3 == 80 && i4 == 73 && i5 == 67) : !(i2 == 80 && i3 == 73 && i4 == 67);
        }
    }

    @Override // toa
    public final float get(Object obj) {
        an4 an4Var = (an4) obj;
        switch (this.a) {
            case 8:
                return an4Var.E;
            default:
                return an4Var.F;
        }
    }

    @Override // fw4
    public final Object j(Object obj) {
        bq6 bq6Var = cv4.m0;
        return 0;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Bundle bundle = (Bundle) task.getResult(IOException.class);
        if (bundle == null) {
            et3.d("SERVICE_NOT_AVAILABLE");
            return null;
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if ("RST".equals(string3)) {
            et3.d("INSTANCE_ID_RESET");
            return null;
        }
        if (string3 != null) {
            et3.d(string3);
            return null;
        }
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        et3.d("SERVICE_NOT_AVAILABLE");
        return null;
    }

    public /* synthetic */ qj4(byte b) {
        this.a = b;
    }
}
