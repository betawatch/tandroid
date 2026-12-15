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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class lm4 implements OnFailureListener, et2, tva, uva, gy4, qy4, gz4, j55, Continuation, m95, k95, l95 {
    public final /* synthetic */ byte a;

    public /* synthetic */ lm4(eq eqVar) {
        this.a = (byte) 24;
    }

    public static /* synthetic */ void f(int i, String str) {
        throw new IllegalArgumentException(str + i);
    }

    public static /* synthetic */ void g(Object obj, Object obj2) {
        throw new ppb("Fragment " + obj + obj2);
    }

    public static /* synthetic */ void h(Object obj, Object obj2, String str) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static /* synthetic */ void i(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void j(String str) {
        throw new RuntimeException(str);
    }

    public static /* synthetic */ void k(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException(str + obj + obj2 + obj3 + obj4);
    }

    @Override // et2
    public final Object H(mo2 mo2Var) {
        sm4 lambda$getComponents$0;
        zm4 components$lambda$0;
        gn4 components$lambda$02;
        jn4 components$lambda$1;
        switch (this.a) {
            case 1:
                lambda$getComponents$0 = FirebaseInstallationsRegistrar.lambda$getComponents$0(mo2Var);
                return lambda$getComponents$0;
            case 2:
            case 4:
            default:
                components$lambda$1 = FirebaseSessionsRegistrar.getComponents$lambda$1(mo2Var);
                return components$lambda$1;
            case 3:
                components$lambda$0 = FirebasePhoneNumberVerificationRegistrar.getComponents$lambda$0(mo2Var);
                return components$lambda$0;
            case 5:
                components$lambda$02 = FirebaseSessionsRegistrar.getComponents$lambda$0(mo2Var);
                return components$lambda$02;
        }
    }

    @Override // m95
    public final String a(TL_wallet.walletStakingPrepared walletstakingprepared) {
        long j = walletstakingprepared.value;
        if (j <= 0 || j > 1500000000) {
            return "WALLET_STAKING_PREPARED_MISMATCH";
        }
        return null;
    }

    @Override // uva
    public final void b(Object obj, float f) {
        up4 up4Var = (up4) obj;
        switch (this.a) {
            case 9:
                WindowManager.LayoutParams layoutParams = up4Var.f;
                up4Var.E = f;
                layoutParams.x = (int) f;
                up4Var.v();
                break;
            default:
                WindowManager.LayoutParams layoutParams2 = up4Var.f;
                up4Var.F = f;
                layoutParams2.y = (int) f;
                up4Var.v();
                break;
        }
    }

    @Override // qy4
    public final void c(Object obj, oy4 oy4Var, int[] iArr) {
        dy4.d((dy4) obj, oy4Var);
    }

    @Override // gy4
    public final boolean d(wu6 wu6Var) {
        byte b = this.a;
        return false;
    }

    @Override // j55
    public final long e() {
        return 0L;
    }

    @Override // tva
    public final float get(Object obj) {
        up4 up4Var = (up4) obj;
        switch (this.a) {
            case 8:
                return up4Var.E;
            default:
                return up4Var.F;
        }
    }

    @Override // j55
    public final void m(int i, int i2, float f, float f2, Matrix matrix) {
        matrix.reset();
        if (i <= 0 || i2 <= 0 || f <= 0.0f || f2 <= 0.0f) {
            return;
        }
        float f3 = i;
        float f4 = i2;
        float max = Math.max(f / f3, f2 / f4);
        matrix.setScale(max, max);
        matrix.postTranslate((f - (f3 * max)) * 0.5f, n4c.z(f4, max, f2, 0.5f));
    }

    @Override // gz4
    public final Object n(Object obj) {
        lu6 lu6Var = dy4.m0;
        return 0;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
    }

    @Override // k95
    public final TL_wallet.WalletStakingAction run() {
        switch (this.a) {
            case 27:
                return new TL_wallet.walletStakingActionWithdrawPending();
            default:
                return new TL_wallet.walletStakingActionDeposit();
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Bundle bundle = (Bundle) task.getResult(IOException.class);
        if (bundle == null) {
            wu3.d("SERVICE_NOT_AVAILABLE");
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
            wu3.d("INSTANCE_ID_RESET");
            return null;
        }
        if (string3 != null) {
            wu3.d(string3);
            return null;
        }
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        wu3.d("SERVICE_NOT_AVAILABLE");
        return null;
    }

    public /* synthetic */ lm4(byte b) {
        this.a = b;
    }

    @Override // l95
    public final long a(TL_wallet.walletStakingPrepared walletstakingprepared) {
        return 0L;
    }
}
