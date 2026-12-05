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
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ol4 implements OnFailureListener, ks2, bta, cta, fx4, px4, fy4, Continuation, g75, e75, f75 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ol4(rp rpVar) {
        this.a = (byte) 23;
    }

    public static /* synthetic */ void e(int i, String str) {
        throw new IllegalArgumentException(str + i);
    }

    public static /* synthetic */ void f(Object obj, Object obj2) {
        throw new rmb("Fragment " + obj + obj2);
    }

    public static /* synthetic */ void g(Object obj, Object obj2, String str) {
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

    @Override // ks2
    public final Object X(rn2 rn2Var) {
        vl4 lambda$getComponents$0;
        cm4 components$lambda$0;
        jm4 components$lambda$02;
        mm4 components$lambda$1;
        switch (this.a) {
            case 1:
                lambda$getComponents$0 = FirebaseInstallationsRegistrar.lambda$getComponents$0(rn2Var);
                return lambda$getComponents$0;
            case 2:
            case 4:
            default:
                components$lambda$1 = FirebaseSessionsRegistrar.getComponents$lambda$1(rn2Var);
                return components$lambda$1;
            case 3:
                components$lambda$0 = FirebasePhoneNumberVerificationRegistrar.getComponents$lambda$0(rn2Var);
                return components$lambda$0;
            case 5:
                components$lambda$02 = FirebaseSessionsRegistrar.getComponents$lambda$0(rn2Var);
                return components$lambda$02;
        }
    }

    @Override // f75
    public final long a(TL_wallet.walletStakingPrepared walletstakingprepared) {
        switch (this.a) {
            case 27:
                return 0L;
            default:
                return -(walletstakingprepared.value - 1000000000);
        }
    }

    @Override // px4
    public final void b(Object obj, nx4 nx4Var, int[] iArr) {
        cx4.d((cx4) obj, nx4Var);
    }

    @Override // fx4
    public final boolean c(ws6 ws6Var) {
        byte b = this.a;
        return false;
    }

    @Override // cta
    public final void d(Object obj, float f) {
        zo4 zo4Var = (zo4) obj;
        switch (this.a) {
            case 9:
                WindowManager.LayoutParams layoutParams = zo4Var.f;
                zo4Var.E = f;
                layoutParams.x = (int) f;
                zo4Var.v();
                break;
            default:
                WindowManager.LayoutParams layoutParams2 = zo4Var.f;
                zo4Var.F = f;
                layoutParams2.y = (int) f;
                zo4Var.v();
                break;
        }
    }

    @Override // bta
    public final float get(Object obj) {
        zo4 zo4Var = (zo4) obj;
        switch (this.a) {
            case 8:
                return zo4Var.E;
            default:
                return zo4Var.F;
        }
    }

    @Override // fy4
    public final Object m(Object obj) {
        ms6 ms6Var = cx4.m0;
        return 0;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
    }

    @Override // e75
    public final TL_wallet.WalletStakingAction run() {
        switch (this.a) {
            case 26:
                return new TL_wallet.walletStakingActionWithdrawPending();
            default:
                return new TL_wallet.walletStakingActionDeposit();
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Bundle bundle = (Bundle) task.getResult(IOException.class);
        if (bundle == null) {
            zt3.d("SERVICE_NOT_AVAILABLE");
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
            zt3.d("INSTANCE_ID_RESET");
            return null;
        }
        if (string3 != null) {
            zt3.d(string3);
            return null;
        }
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        zt3.d("SERVICE_NOT_AVAILABLE");
        return null;
    }

    public /* synthetic */ ol4(byte b) {
        this.a = b;
    }

    @Override // g75
    public final String a(TL_wallet.walletStakingPrepared walletstakingprepared) {
        long j = walletstakingprepared.value;
        if (j <= 0 || j > 1500000000) {
            return "WALLET_STAKING_PREPARED_MISMATCH";
        }
        return null;
    }
}
