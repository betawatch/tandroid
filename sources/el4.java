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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class el4 implements OnFailureListener, js2, pra, qra, vw4, gx4, wx4, Continuation, x65, v65, w65 {
    public final /* synthetic */ byte a;

    public /* synthetic */ el4(qp qpVar) {
        this.a = (byte) 23;
    }

    public static /* synthetic */ void e(int i, String str) {
        throw new IllegalArgumentException(str + i);
    }

    public static /* synthetic */ void f(Object obj, Object obj2) {
        throw new elb("Fragment " + obj + obj2);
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

    public static /* synthetic */ void k(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException(str + obj + obj2 + obj3 + obj4);
    }

    @Override // js2
    public final Object X(rn2 rn2Var) {
        ll4 lambda$getComponents$0;
        sl4 components$lambda$0;
        am4 components$lambda$02;
        dm4 components$lambda$1;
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

    @Override // w65
    public final long a(TL_wallet.walletStakingPrepared walletstakingprepared) {
        switch (this.a) {
            case 27:
                return 0L;
            default:
                return -(walletstakingprepared.value - 1000000000);
        }
    }

    @Override // gx4
    public final void b(Object obj, ex4 ex4Var, int[] iArr) {
        sw4.d((sw4) obj, ex4Var);
    }

    @Override // vw4
    public final boolean c(ls6 ls6Var) {
        byte b = this.a;
        return false;
    }

    @Override // qra
    public final void d(Object obj, float f) {
        qo4 qo4Var = (qo4) obj;
        switch (this.a) {
            case 9:
                WindowManager.LayoutParams layoutParams = qo4Var.f;
                qo4Var.E = f;
                layoutParams.x = (int) f;
                qo4Var.v();
                break;
            default:
                WindowManager.LayoutParams layoutParams2 = qo4Var.f;
                qo4Var.F = f;
                layoutParams2.y = (int) f;
                qo4Var.v();
                break;
        }
    }

    @Override // pra
    public final float get(Object obj) {
        qo4 qo4Var = (qo4) obj;
        switch (this.a) {
            case 8:
                return qo4Var.E;
            default:
                return qo4Var.F;
        }
    }

    @Override // wx4
    public final Object j(Object obj) {
        bs6 bs6Var = sw4.m0;
        return 0;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
    }

    @Override // v65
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
            xt3.e("SERVICE_NOT_AVAILABLE");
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
            xt3.e("INSTANCE_ID_RESET");
            return null;
        }
        if (string3 != null) {
            xt3.e(string3);
            return null;
        }
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        xt3.e("SERVICE_NOT_AVAILABLE");
        return null;
    }

    public /* synthetic */ el4(byte b) {
        this.a = b;
    }

    @Override // x65
    public final String a(TL_wallet.walletStakingPrepared walletstakingprepared) {
        long j = walletstakingprepared.value;
        if (j <= 0 || j > 1500000000) {
            return "WALLET_STAKING_PREPARED_MISMATCH";
        }
        return null;
    }
}
