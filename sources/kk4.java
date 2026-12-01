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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class kk4 implements OnFailureListener, wr2, zqa, ara, bw4, lw4, bx4, Continuation, c65, a65, b65 {
    public final /* synthetic */ byte a;

    public /* synthetic */ kk4(dp dpVar) {
        this.a = (byte) 23;
    }

    public static /* synthetic */ void e(int i, String str) {
        throw new IllegalArgumentException(str + i);
    }

    public static /* synthetic */ void f(Object obj, Object obj2) {
        throw new lkb("Fragment " + obj + obj2);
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

    @Override // wr2
    public final Object X(dn2 dn2Var) {
        rk4 lambda$getComponents$0;
        yk4 components$lambda$0;
        fl4 components$lambda$02;
        il4 components$lambda$1;
        switch (this.a) {
            case 1:
                lambda$getComponents$0 = FirebaseInstallationsRegistrar.lambda$getComponents$0(dn2Var);
                return lambda$getComponents$0;
            case 2:
            case 4:
            default:
                components$lambda$1 = FirebaseSessionsRegistrar.getComponents$lambda$1(dn2Var);
                return components$lambda$1;
            case 3:
                components$lambda$0 = FirebasePhoneNumberVerificationRegistrar.getComponents$lambda$0(dn2Var);
                return components$lambda$0;
            case 5:
                components$lambda$02 = FirebaseSessionsRegistrar.getComponents$lambda$0(dn2Var);
                return components$lambda$02;
        }
    }

    @Override // b65
    public final long a(TL_wallet.walletStakingPrepared walletstakingprepared) {
        switch (this.a) {
            case 27:
                return 0L;
            default:
                return -(walletstakingprepared.value - 1000000000);
        }
    }

    @Override // lw4
    public final void b(Object obj, jw4 jw4Var, int[] iArr) {
        yv4.d((yv4) obj, jw4Var);
    }

    @Override // bw4
    public final boolean c(rr6 rr6Var) {
        byte b = this.a;
        return false;
    }

    @Override // ara
    public final void d(Object obj, float f) {
        wn4 wn4Var = (wn4) obj;
        switch (this.a) {
            case 9:
                WindowManager.LayoutParams layoutParams = wn4Var.f;
                wn4Var.E = f;
                layoutParams.x = (int) f;
                wn4Var.v();
                break;
            default:
                WindowManager.LayoutParams layoutParams2 = wn4Var.f;
                wn4Var.F = f;
                layoutParams2.y = (int) f;
                wn4Var.v();
                break;
        }
    }

    @Override // zqa
    public final float get(Object obj) {
        wn4 wn4Var = (wn4) obj;
        switch (this.a) {
            case 8:
                return wn4Var.E;
            default:
                return wn4Var.F;
        }
    }

    @Override // bx4
    public final Object j(Object obj) {
        hr6 hr6Var = yv4.m0;
        return 0;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
    }

    @Override // a65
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
            dt3.e("SERVICE_NOT_AVAILABLE");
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
            dt3.e("INSTANCE_ID_RESET");
            return null;
        }
        if (string3 != null) {
            dt3.e(string3);
            return null;
        }
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        dt3.e("SERVICE_NOT_AVAILABLE");
        return null;
    }

    public /* synthetic */ kk4(byte b) {
        this.a = b;
    }

    @Override // c65
    public final String a(TL_wallet.walletStakingPrepared walletstakingprepared) {
        long j = walletstakingprepared.value;
        if (j <= 0 || j > 1500000000) {
            return "WALLET_STAKING_PREPARED_MISMATCH";
        }
        return null;
    }
}
