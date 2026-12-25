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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class hr4 implements OnFailureListener, kv2, l4b, m4b, j35, t35, j45, db5, Continuation {
    public final /* synthetic */ byte a;

    public /* synthetic */ hr4(fr frVar) {
        this.a = (byte) 28;
    }

    public static /* synthetic */ void d(Object obj, Object obj2) {
        throw new kyb("Fragment " + obj + obj2);
    }

    public static /* synthetic */ void e(Object obj, Object obj2, String str) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static /* synthetic */ void f(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void g(String str) {
        throw new RuntimeException(str);
    }

    public static /* synthetic */ void h(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException(str + obj + obj2 + obj3 + obj4);
    }

    @Override // t35
    public final void a(Object obj, r35 r35Var, int[] iArr) {
        g35.d((g35) obj, r35Var);
    }

    @Override // m4b
    public final void b(Object obj, float f) {
        qu4 qu4Var = (qu4) obj;
        switch (this.a) {
            case 14:
                WindowManager.LayoutParams layoutParams = qu4Var.g;
                qu4Var.F = f;
                layoutParams.x = (int) f;
                qu4Var.v();
                break;
            default:
                WindowManager.LayoutParams layoutParams2 = qu4Var.g;
                qu4Var.G = f;
                layoutParams2.y = (int) f;
                qu4Var.v();
                break;
        }
    }

    @Override // j35
    public final boolean c(l17 l17Var) {
        byte b = this.a;
        return false;
    }

    @Override // l4b
    public final float get(Object obj) {
        qu4 qu4Var = (qu4) obj;
        switch (this.a) {
            case 13:
                return qu4Var.F;
            default:
                return qu4Var.G;
        }
    }

    @Override // j45
    public final Object l(Object obj) {
        b17 b17Var = g35.p0;
        return 0;
    }

    @Override // db5
    public final long o() {
        return 0L;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Bundle bundle = (Bundle) task.getResult(IOException.class);
        if (bundle == null) {
            fv3.e("SERVICE_NOT_AVAILABLE");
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
            fv3.e("INSTANCE_ID_RESET");
            return null;
        }
        if (string3 != null) {
            fv3.e(string3);
            return null;
        }
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        fv3.e("SERVICE_NOT_AVAILABLE");
        return null;
    }

    @Override // kv2
    public final Object w(pq2 pq2Var) {
        or4 lambda$getComponents$0;
        vr4 components$lambda$0;
        cs4 components$lambda$02;
        fs4 components$lambda$1;
        switch (this.a) {
            case 6:
                lambda$getComponents$0 = FirebaseInstallationsRegistrar.lambda$getComponents$0(pq2Var);
                return lambda$getComponents$0;
            case 7:
            case 9:
            default:
                components$lambda$1 = FirebaseSessionsRegistrar.getComponents$lambda$1(pq2Var);
                return components$lambda$1;
            case 8:
                components$lambda$0 = FirebasePhoneNumberVerificationRegistrar.getComponents$lambda$0(pq2Var);
                return components$lambda$0;
            case 10:
                components$lambda$02 = FirebaseSessionsRegistrar.getComponents$lambda$0(pq2Var);
                return components$lambda$02;
        }
    }

    @Override // db5
    public final void z(int i, int i2, float f, float f2, Matrix matrix) {
        matrix.reset();
        if (i <= 0 || i2 <= 0 || f <= 0.0f || f2 <= 0.0f) {
            return;
        }
        float f3 = i;
        float f4 = i2;
        float max = Math.max(f / f3, f2 / f4);
        matrix.setScale(max, max);
        matrix.postTranslate((f - (f3 * max)) * 0.5f, bxb.B(f4, max, f2, 0.5f));
    }

    public /* synthetic */ hr4(byte b) {
        this.a = b;
    }
}
