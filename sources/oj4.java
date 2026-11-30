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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class oj4 implements OnFailureListener, dr2, spa, tpa, fv4, pv4, fw4, Continuation, f55, d55, e55 {
    public final /* synthetic */ byte a;

    public /* synthetic */ oj4(ep epVar) {
        this.a = (byte) 23;
    }

    public static /* synthetic */ void e(int i, String str) {
        throw new IllegalArgumentException(str + i);
    }

    public static /* synthetic */ void f(Object obj, Object obj2) {
        throw new fjb("Fragment " + obj + obj2);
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

    @Override // e55
    public final long a(TL_wallet.walletStakingPrepared walletstakingprepared) {
        switch (this.a) {
            case 27:
                return 0L;
            default:
                return -(walletstakingprepared.value - 1000000000);
        }
    }

    @Override // pv4
    public final void b(Object obj, nv4 nv4Var, int[] iArr) {
        cv4.d((cv4) obj, nv4Var);
    }

    @Override // dr2
    public final Object b0(km2 km2Var) {
        vj4 lambda$getComponents$0;
        ck4 components$lambda$0;
        jk4 components$lambda$02;
        mk4 components$lambda$1;
        switch (this.a) {
            case 1:
                lambda$getComponents$0 = FirebaseInstallationsRegistrar.lambda$getComponents$0(km2Var);
                return lambda$getComponents$0;
            case 2:
            case 4:
            default:
                components$lambda$1 = FirebaseSessionsRegistrar.getComponents$lambda$1(km2Var);
                return components$lambda$1;
            case 3:
                components$lambda$0 = FirebasePhoneNumberVerificationRegistrar.getComponents$lambda$0(km2Var);
                return components$lambda$0;
            case 5:
                components$lambda$02 = FirebaseSessionsRegistrar.getComponents$lambda$0(km2Var);
                return components$lambda$02;
        }
    }

    @Override // fv4
    public final boolean c(uq6 uq6Var) {
        byte b = this.a;
        return false;
    }

    @Override // tpa
    public final void d(Object obj, float f) {
        zm4 zm4Var = (zm4) obj;
        switch (this.a) {
            case 9:
                WindowManager.LayoutParams layoutParams = zm4Var.f;
                zm4Var.E = f;
                layoutParams.x = (int) f;
                zm4Var.v();
                break;
            default:
                WindowManager.LayoutParams layoutParams2 = zm4Var.f;
                zm4Var.F = f;
                layoutParams2.y = (int) f;
                zm4Var.v();
                break;
        }
    }

    @Override // spa
    public final float get(Object obj) {
        zm4 zm4Var = (zm4) obj;
        switch (this.a) {
            case 8:
                return zm4Var.E;
            default:
                return zm4Var.F;
        }
    }

    @Override // fw4
    public final Object k(Object obj) {
        kq6 kq6Var = cv4.m0;
        return 0;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
    }

    @Override // d55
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
            js3.e("SERVICE_NOT_AVAILABLE");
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
            js3.e("INSTANCE_ID_RESET");
            return null;
        }
        if (string3 != null) {
            js3.e(string3);
            return null;
        }
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        js3.e("SERVICE_NOT_AVAILABLE");
        return null;
    }

    public /* synthetic */ oj4(byte b) {
        this.a = b;
    }

    @Override // f55
    public final String a(TL_wallet.walletStakingPrepared walletstakingprepared) {
        long j = walletstakingprepared.value;
        if (j <= 0 || j > 1500000000) {
            return "WALLET_STAKING_PREPARED_MISMATCH";
        }
        return null;
    }
}
