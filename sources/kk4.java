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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class kk4 implements OnFailureListener, wr2, yqa, zqa, cw4, mw4, cx4, Continuation, d65, b65, c65 {
    public final /* synthetic */ byte a;

    public /* synthetic */ kk4(dp dpVar) {
        this.a = (byte) 23;
    }

    public static /* synthetic */ void e(int i, String str) {
        throw new IllegalArgumentException(str + i);
    }

    public static /* synthetic */ void f(Object obj, Object obj2) {
        throw new kkb("Fragment " + obj + obj2);
    }

    public static /* synthetic */ void g(Object obj, Object obj2, String str) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static /* synthetic */ void h(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void j(String str) {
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

    @Override // c65
    public final long a(TL_wallet.walletStakingPrepared walletstakingprepared) {
        switch (this.a) {
            case 27:
                return 0L;
            default:
                return -(walletstakingprepared.value - 1000000000);
        }
    }

    @Override // zqa
    public final void b(Object obj, float f) {
        xn4 xn4Var = (xn4) obj;
        switch (this.a) {
            case 9:
                WindowManager.LayoutParams layoutParams = xn4Var.f;
                xn4Var.E = f;
                layoutParams.x = (int) f;
                xn4Var.v();
                break;
            default:
                WindowManager.LayoutParams layoutParams2 = xn4Var.f;
                xn4Var.F = f;
                layoutParams2.y = (int) f;
                xn4Var.v();
                break;
        }
    }

    @Override // cw4
    public final boolean c(sr6 sr6Var) {
        byte b = this.a;
        return false;
    }

    @Override // mw4
    public final void d(Object obj, kw4 kw4Var, int[] iArr) {
        zv4.d((zv4) obj, kw4Var);
    }

    @Override // yqa
    public final float get(Object obj) {
        xn4 xn4Var = (xn4) obj;
        switch (this.a) {
            case 8:
                return xn4Var.E;
            default:
                return xn4Var.F;
        }
    }

    @Override // cx4
    public final Object i(Object obj) {
        ir6 ir6Var = zv4.m0;
        return 0;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
    }

    @Override // b65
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

    public /* synthetic */ kk4(byte b) {
        this.a = b;
    }

    @Override // d65
    public final String a(TL_wallet.walletStakingPrepared walletstakingprepared) {
        long j = walletstakingprepared.value;
        if (j <= 0 || j > 1500000000) {
            return "WALLET_STAKING_PREPARED_MISMATCH";
        }
        return null;
    }
}
