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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class tk4 implements OnFailureListener, ar2, fpa, gpa, qw4, ax4, qx4, e45, Continuation, e85 {
    public final /* synthetic */ byte a;

    public /* synthetic */ tk4(sq sqVar) {
        this.a = (byte) 27;
    }

    public static /* synthetic */ void e(Object obj, Object obj2) {
        throw new jib("Fragment " + obj + obj2);
    }

    public static /* synthetic */ void f(Object obj, Object obj2, String str) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static /* synthetic */ void g(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void h(String str) {
        throw new RuntimeException(str);
    }

    public static /* synthetic */ void i(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException(str + obj + obj2 + obj3 + obj4);
    }

    @Override // e45
    public final void L(int i, int i2, float f, float f2, Matrix matrix) {
        matrix.reset();
        if (i <= 0 || i2 <= 0 || f <= 0.0f || f2 <= 0.0f) {
            return;
        }
        float f3 = i;
        float f4 = i2;
        float max = Math.max(f / f3, f2 / f4);
        matrix.setScale(max, max);
        matrix.postTranslate((f - (f3 * max)) * 0.5f, loa.B(f4, max, f2, 0.5f));
    }

    @Override // e85
    public final long a(dvd dvdVar) {
        return -(dvdVar.value - 1000000000);
    }

    @Override // ax4
    public final void b(Object obj, yw4 yw4Var, int[] iArr) {
        nw4.d((nw4) obj, yw4Var);
    }

    @Override // gpa
    public final void c(Object obj, float f) {
        do4 do4Var = (do4) obj;
        switch (this.a) {
            case 13:
                WindowManager.LayoutParams layoutParams = do4Var.g;
                do4Var.F = f;
                layoutParams.x = (int) f;
                do4Var.v();
                break;
            default:
                WindowManager.LayoutParams layoutParams2 = do4Var.g;
                do4Var.G = f;
                layoutParams2.y = (int) f;
                do4Var.v();
                break;
        }
    }

    @Override // qw4
    public final boolean d(ds6 ds6Var) {
        byte b = this.a;
        return false;
    }

    @Override // fpa
    public final float get(Object obj) {
        do4 do4Var = (do4) obj;
        switch (this.a) {
            case 12:
                return do4Var.F;
            default:
                return do4Var.G;
        }
    }

    @Override // qx4
    public final Object k(Object obj) {
        ur6 ur6Var = nw4.p0;
        return 0;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
    }

    @Override // ar2
    public final Object p0(hm2 hm2Var) {
        al4 lambda$getComponents$0;
        hl4 components$lambda$0;
        ol4 components$lambda$02;
        rl4 components$lambda$1;
        switch (this.a) {
            case 5:
                lambda$getComponents$0 = FirebaseInstallationsRegistrar.lambda$getComponents$0(hm2Var);
                return lambda$getComponents$0;
            case 6:
            case 8:
            default:
                components$lambda$1 = FirebaseSessionsRegistrar.getComponents$lambda$1(hm2Var);
                return components$lambda$1;
            case 7:
                components$lambda$0 = FirebasePhoneNumberVerificationRegistrar.getComponents$lambda$0(hm2Var);
                return components$lambda$0;
            case 9:
                components$lambda$02 = FirebaseSessionsRegistrar.getComponents$lambda$0(hm2Var);
                return components$lambda$02;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Bundle bundle = (Bundle) task.getResult(IOException.class);
        if (bundle == null) {
            qf6.o("SERVICE_NOT_AVAILABLE");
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
            qf6.o("INSTANCE_ID_RESET");
            return null;
        }
        if (string3 != null) {
            qf6.o(string3);
            return null;
        }
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        qf6.o("SERVICE_NOT_AVAILABLE");
        return null;
    }

    @Override // e45
    public final long z() {
        return 0L;
    }

    public /* synthetic */ tk4(byte b) {
        this.a = b;
    }
}
