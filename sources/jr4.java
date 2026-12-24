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
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class jr4 implements OnFailureListener, mv2, k5b, l5b, l35, v35, l45, fb5, Continuation, jf5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ jr4(fr frVar) {
        this.a = (byte) 27;
    }

    public static /* synthetic */ void e(Object obj, Object obj2) {
        throw new rzb("Fragment " + obj + obj2);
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

    @Override // jf5
    public final String a(TL_wallet.walletStakingPrepared walletstakingprepared) {
        long j = walletstakingprepared.value;
        if (j <= 0 || j > 1500000000) {
            return "WALLET_STAKING_PREPARED_MISMATCH";
        }
        return null;
    }

    @Override // l5b
    public final void b(Object obj, float f) {
        su4 su4Var = (su4) obj;
        switch (this.a) {
            case 13:
                WindowManager.LayoutParams layoutParams = su4Var.g;
                su4Var.F = f;
                layoutParams.x = (int) f;
                su4Var.v();
                break;
            default:
                WindowManager.LayoutParams layoutParams2 = su4Var.g;
                su4Var.G = f;
                layoutParams2.y = (int) f;
                su4Var.v();
                break;
        }
    }

    @Override // v35
    public final void c(Object obj, t35 t35Var, int[] iArr) {
        i35.d((i35) obj, t35Var);
    }

    @Override // l35
    public final boolean d(a27 a27Var) {
        byte b = this.a;
        return false;
    }

    @Override // k5b
    public final float get(Object obj) {
        su4 su4Var = (su4) obj;
        switch (this.a) {
            case 12:
                return su4Var.F;
            default:
                return su4Var.G;
        }
    }

    @Override // l45
    public final Object l(Object obj) {
        q17 q17Var = i35.p0;
        return 0;
    }

    @Override // fb5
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
            wo6.o("SERVICE_NOT_AVAILABLE");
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
            wo6.o("INSTANCE_ID_RESET");
            return null;
        }
        if (string3 != null) {
            wo6.o(string3);
            return null;
        }
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        wo6.o("SERVICE_NOT_AVAILABLE");
        return null;
    }

    @Override // mv2
    public final Object w(rq2 rq2Var) {
        qr4 lambda$getComponents$0;
        xr4 components$lambda$0;
        es4 components$lambda$02;
        hs4 components$lambda$1;
        switch (this.a) {
            case 5:
                lambda$getComponents$0 = FirebaseInstallationsRegistrar.lambda$getComponents$0(rq2Var);
                return lambda$getComponents$0;
            case 6:
            case 8:
            default:
                components$lambda$1 = FirebaseSessionsRegistrar.getComponents$lambda$1(rq2Var);
                return components$lambda$1;
            case 7:
                components$lambda$0 = FirebasePhoneNumberVerificationRegistrar.getComponents$lambda$0(rq2Var);
                return components$lambda$0;
            case 9:
                components$lambda$02 = FirebaseSessionsRegistrar.getComponents$lambda$0(rq2Var);
                return components$lambda$02;
        }
    }

    @Override // fb5
    public final void z(int i, int i2, float f, float f2, Matrix matrix) {
        matrix.reset();
        if (i <= 0 || i2 <= 0 || f <= 0.0f || f2 <= 0.0f) {
            return;
        }
        float f3 = i;
        float f4 = i2;
        float max = Math.max(f / f3, f2 / f4);
        matrix.setScale(max, max);
        matrix.postTranslate((f - (f3 * max)) * 0.5f, xyb.B(f4, max, f2, 0.5f));
    }

    public /* synthetic */ jr4(byte b) {
        this.a = b;
    }
}
