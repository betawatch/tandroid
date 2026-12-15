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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class im4 implements OnFailureListener, et2, nva, ova, by4, ly4, bz4, e55, Continuation, h95, f95, g95 {
    public final /* synthetic */ byte a;

    public /* synthetic */ im4(eq eqVar) {
        this.a = (byte) 24;
    }

    public static /* synthetic */ void f(int i, String str) {
        throw new IllegalArgumentException(str + i);
    }

    public static /* synthetic */ void g(Object obj, Object obj2) {
        throw new cpb("Fragment " + obj + obj2);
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
        pm4 lambda$getComponents$0;
        wm4 components$lambda$0;
        dn4 components$lambda$02;
        gn4 components$lambda$1;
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

    @Override // h95
    public final String a(TL_wallet.walletStakingPrepared walletstakingprepared) {
        long j = walletstakingprepared.value;
        if (j <= 0 || j > 1500000000) {
            return "WALLET_STAKING_PREPARED_MISMATCH";
        }
        return null;
    }

    @Override // ova
    public final void b(Object obj, float f) {
        rp4 rp4Var = (rp4) obj;
        switch (this.a) {
            case 9:
                WindowManager.LayoutParams layoutParams = rp4Var.f;
                rp4Var.E = f;
                layoutParams.x = (int) f;
                rp4Var.v();
                break;
            default:
                WindowManager.LayoutParams layoutParams2 = rp4Var.f;
                rp4Var.F = f;
                layoutParams2.y = (int) f;
                rp4Var.v();
                break;
        }
    }

    @Override // ly4
    public final void c(Object obj, jy4 jy4Var, int[] iArr) {
        yx4.d((yx4) obj, jy4Var);
    }

    @Override // by4
    public final boolean d(qu6 qu6Var) {
        byte b = this.a;
        return false;
    }

    @Override // e55
    public final long e() {
        return 0L;
    }

    @Override // nva
    public final float get(Object obj) {
        rp4 rp4Var = (rp4) obj;
        switch (this.a) {
            case 8:
                return rp4Var.E;
            default:
                return rp4Var.F;
        }
    }

    @Override // e55
    public final void m(int i, int i2, float f, float f2, Matrix matrix) {
        matrix.reset();
        if (i <= 0 || i2 <= 0 || f <= 0.0f || f2 <= 0.0f) {
            return;
        }
        float f3 = i;
        float f4 = i2;
        float max = Math.max(f / f3, f2 / f4);
        matrix.setScale(max, max);
        matrix.postTranslate((f - (f3 * max)) * 0.5f, c4c.z(f4, max, f2, 0.5f));
    }

    @Override // bz4
    public final Object n(Object obj) {
        gu6 gu6Var = yx4.m0;
        return 0;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
    }

    @Override // f95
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
            tu3.d("SERVICE_NOT_AVAILABLE");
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
            tu3.d("INSTANCE_ID_RESET");
            return null;
        }
        if (string3 != null) {
            tu3.d(string3);
            return null;
        }
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        tu3.d("SERVICE_NOT_AVAILABLE");
        return null;
    }

    public /* synthetic */ im4(byte b) {
        this.a = b;
    }

    @Override // g95
    public final long a(TL_wallet.walletStakingPrepared walletstakingprepared) {
        return 0L;
    }
}
