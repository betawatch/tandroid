// default package

import android.graphics.Matrix;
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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ar4 implements OnFailureListener, ev2, d5b, e5b, f35, q35, g45, za5, Continuation, af5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ar4(dr drVar) {
        this.a = (byte) 27;
    }

    public static /* synthetic */ void e(Object obj, Object obj2) {
        throw new kzb("Fragment " + obj + obj2);
    }

    public static /* synthetic */ void f(Object obj, Object obj2, String str) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static /* synthetic */ void h(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void i(String str) {
        throw new RuntimeException(str);
    }

    public static /* synthetic */ void j(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException(str + obj + obj2 + obj3 + obj4);
    }

    @Override // za5
    public final void I(int i, int i2, float f, float f2, Matrix matrix) {
        matrix.reset();
        if (i <= 0 || i2 <= 0 || f <= 0.0f || f2 <= 0.0f) {
            return;
        }
        float f3 = i;
        float f4 = i2;
        float max = Math.max(f / f3, f2 / f4);
        matrix.setScale(max, max);
        matrix.postTranslate((f - (f3 * max)) * 0.5f, ayb.B(f4, max, f2, 0.5f));
    }

    @Override // af5
    public final long a(yqc yqcVar) {
        return -(yqcVar.value - 1000000000);
    }

    @Override // e5b
    public final void b(Object obj, float f) {
        mu4 mu4Var = (mu4) obj;
        switch (this.a) {
            case 13:
                WindowManager.LayoutParams layoutParams = mu4Var.g;
                mu4Var.F = f;
                layoutParams.x = (int) f;
                mu4Var.v();
                break;
            default:
                WindowManager.LayoutParams layoutParams2 = mu4Var.g;
                mu4Var.G = f;
                layoutParams2.y = (int) f;
                mu4Var.v();
                break;
        }
    }

    @Override // q35
    public final void c(Object obj, o35 o35Var, int[] iArr) {
        c35.d((c35) obj, o35Var);
    }

    @Override // f35
    public final boolean d(t17 t17Var) {
        byte b = this.a;
        return false;
    }

    @Override // za5
    public final long g() {
        return 0L;
    }

    @Override // d5b
    public final float get(Object obj) {
        mu4 mu4Var = (mu4) obj;
        switch (this.a) {
            case 12:
                return mu4Var.F;
            default:
                return mu4Var.G;
        }
    }

    @Override // g45
    public final Object k(Object obj) {
        j17 j17Var = c35.p0;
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
            po6.o("SERVICE_NOT_AVAILABLE");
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
            po6.o("INSTANCE_ID_RESET");
            return null;
        }
        if (string3 != null) {
            po6.o(string3);
            return null;
        }
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        po6.o("SERVICE_NOT_AVAILABLE");
        return null;
    }

    @Override // ev2
    public final Object x(jq2 jq2Var) {
        hr4 lambda$getComponents$0;
        or4 components$lambda$0;
        vr4 components$lambda$02;
        yr4 components$lambda$1;
        switch (this.a) {
            case 5:
                lambda$getComponents$0 = FirebaseInstallationsRegistrar.lambda$getComponents$0(jq2Var);
                return lambda$getComponents$0;
            case 6:
            case 8:
            default:
                components$lambda$1 = FirebaseSessionsRegistrar.getComponents$lambda$1(jq2Var);
                return components$lambda$1;
            case 7:
                components$lambda$0 = FirebasePhoneNumberVerificationRegistrar.getComponents$lambda$0(jq2Var);
                return components$lambda$0;
            case 9:
                components$lambda$02 = FirebaseSessionsRegistrar.getComponents$lambda$0(jq2Var);
                return components$lambda$02;
        }
    }

    public /* synthetic */ ar4(byte b) {
        this.a = b;
    }
}
