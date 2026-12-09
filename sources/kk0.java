// default package

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import java.security.Signature;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class kk0 extends qs4 {
    public final Handler l0 = new Handler(Looper.getMainLooper());
    public vk0 m0;

    @Override // qs4
    public final void H() {
        this.V = true;
        if (Build.VERSION.SDK_INT == 29 && q1e.b(this.m0.c())) {
            vk0 vk0Var = this.m0;
            vk0Var.o = true;
            this.l0.postDelayed(new jk0(vk0Var, (byte) 2), 250L);
        }
    }

    @Override // qs4
    public final void I() {
        this.V = true;
        if (Build.VERSION.SDK_INT >= 29 || this.m0.m) {
            return;
        }
        ts4 k = k();
        if (k == null || !k.isChangingConfigurations()) {
            O(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O(int i) {
        if (i == 3 || !this.m0.o) {
            if (S()) {
                this.m0.j = i;
                if (i == 1) {
                    V(10, tte.a(n(), 10));
                }
            }
            vk0 vk0Var = this.m0;
            jj2 jj2Var = vk0Var.g;
            if (jj2Var == null) {
                jj2Var = new jj2((byte) 13, false);
                vk0Var.g = jj2Var;
            }
            CancellationSignal cancellationSignal = (CancellationSignal) jj2Var.b;
            if (cancellationSignal != null) {
                try {
                    hc1.a(cancellationSignal);
                } catch (NullPointerException e) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                jj2Var.b = null;
            }
            w41 w41Var = (w41) jj2Var.c;
            if (w41Var != null) {
                try {
                    w41Var.h();
                } catch (NullPointerException e2) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e2);
                }
                jj2Var.c = null;
            }
        }
    }

    public final void P() {
        this.m0.k = false;
        Q();
        if (!this.m0.m && t()) {
            se0 se0Var = new se0(p());
            se0Var.h(this);
            se0Var.e(true, true);
        }
        Context n = n();
        if (n != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT != 29 || str == null) {
                return;
            }
            for (String str2 : n.getResources().getStringArray(R.array.delay_showing_prompt_models)) {
                if (str.equals(str2)) {
                    vk0 vk0Var = this.m0;
                    vk0Var.n = true;
                    this.l0.postDelayed(new jk0(vk0Var, (byte) 1), 600L);
                    return;
                }
            }
        }
    }

    public final void Q() {
        this.m0.k = false;
        if (t()) {
            ut4 p = p();
            kl4 kl4Var = (kl4) p.D("androidx.biometric.FingerprintDialogFragment");
            if (kl4Var != null) {
                if (kl4Var.t()) {
                    kl4Var.O(false);
                    return;
                }
                se0 se0Var = new se0(p);
                se0Var.h(kl4Var);
                se0Var.e(true, true);
            }
        }
    }

    public final boolean R() {
        return Build.VERSION.SDK_INT <= 28 && q1e.b(this.m0.c());
    }

    public final boolean S() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            ts4 k = k();
            if (k != null && this.m0.e != null) {
                String str = Build.MANUFACTURER;
                String str2 = Build.MODEL;
                if (i == 28) {
                    if (str != null) {
                        for (String str3 : k.getResources().getStringArray(R.array.crypto_fingerprint_fallback_vendors)) {
                            if (str.equalsIgnoreCase(str3)) {
                                break;
                            }
                        }
                    }
                    String str4 = Build.MODEL;
                    if (str4 != null) {
                        for (String str5 : k.getResources().getStringArray(R.array.crypto_fingerprint_fallback_prefixes)) {
                            if (!str4.startsWith(str5)) {
                            }
                        }
                    }
                }
            }
            if (Build.VERSION.SDK_INT != 28) {
                return false;
            }
            Context n = n();
            return n == null || n.getPackageManager() == null || !h28.a(n.getPackageManager());
        }
        return true;
    }

    public final void T() {
        ts4 k = k();
        if (k == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a = j36.a(k);
        if (a == null) {
            U(12, q(R.string.generic_error_no_keyguard));
            return;
        }
        vk0 vk0Var = this.m0;
        rk0 rk0Var = vk0Var.d;
        String str = rk0Var != null ? rk0Var.a : null;
        vk0Var.getClass();
        rk0 rk0Var2 = this.m0.d;
        Intent a2 = ek0.a(a, str, rk0Var2 != null ? rk0Var2.b : null);
        if (a2 == null) {
            U(14, q(R.string.generic_error_no_device_credential));
            return;
        }
        this.m0.m = true;
        if (S()) {
            Q();
        }
        a2.setFlags(134742016);
        startActivityForResult(a2, 1);
    }

    public final void U(int i, CharSequence charSequence) {
        V(i, charSequence);
        P();
    }

    public final void V(int i, CharSequence charSequence) {
        vk0 vk0Var = this.m0;
        if (vk0Var.m) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
            return;
        }
        if (!vk0Var.l) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
            return;
        }
        vk0Var.l = false;
        Executor executor = vk0Var.b;
        if (executor == null) {
            executor = new ik0((byte) 1);
        }
        executor.execute(new ak0(this, i, charSequence, (byte) 0));
    }

    public final void W(pk0 pk0Var) {
        vk0 vk0Var = this.m0;
        if (vk0Var.l) {
            boolean z = false;
            vk0Var.l = false;
            Executor executor = vk0Var.b;
            if (executor == null) {
                executor = new ik0((byte) 1);
            }
            executor.execute(new iw4(this, pk0Var, z, (byte) 3));
        } else {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        }
        P();
    }

    public final void X(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = q(R.string.default_error_msg);
        }
        this.m0.d(2);
        vk0 vk0Var = this.m0;
        qp7 qp7Var = vk0Var.y;
        if (qp7Var == null) {
            qp7Var = new qp7();
            vk0Var.y = qp7Var;
        }
        vk0.f(qp7Var, charSequence);
    }

    public final void Y() {
        int i;
        CancellationSignal cancellationSignal;
        if (this.m0.k) {
            return;
        }
        if (n() == null) {
            Log.w("BiometricFragment", "Not showing biometric prompt. Context is null.");
            return;
        }
        vk0 vk0Var = this.m0;
        vk0Var.k = true;
        vk0Var.l = true;
        byte b = 13;
        boolean z = false;
        String str = null;
        r5 = null;
        r5 = null;
        r5 = null;
        xo3 xo3Var = null;
        if (!S()) {
            BiometricPrompt.Builder d = fk0.d(K().getApplicationContext());
            vk0 vk0Var2 = this.m0;
            rk0 rk0Var = vk0Var2.d;
            String str2 = rk0Var != null ? rk0Var.a : null;
            vk0Var2.getClass();
            rk0 rk0Var2 = this.m0.d;
            String str3 = rk0Var2 != null ? rk0Var2.b : null;
            if (str2 != null) {
                fk0.g(d, str2);
            }
            if (str3 != null) {
                fk0.e(d, str3);
            }
            vk0 vk0Var3 = this.m0;
            String str4 = vk0Var3.i;
            if (str4 != null) {
                str = str4;
            } else {
                rk0 rk0Var3 = vk0Var3.d;
                if (rk0Var3 != null && (str = rk0Var3.c) == null) {
                    str = "";
                }
            }
            if (!TextUtils.isEmpty(str)) {
                Executor executor = this.m0.b;
                if (executor == null) {
                    executor = new ik0((byte) 1);
                }
                vk0 vk0Var4 = this.m0;
                uk0 uk0Var = vk0Var4.h;
                if (uk0Var == null) {
                    uk0Var = new uk0(vk0Var4);
                    vk0Var4.h = uk0Var;
                }
                fk0.f(d, str, executor, uk0Var);
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29) {
                rk0 rk0Var4 = this.m0.d;
                gk0.a(d, true);
            }
            int c = this.m0.c();
            if (i2 >= 30) {
                hk0.a(d, c);
            } else if (i2 >= 29) {
                gk0.b(d, q1e.b(c));
            }
            BiometricPrompt c2 = fk0.c(d);
            Context n = n();
            BiometricPrompt.CryptoObject b2 = gpe.b(this.m0.e);
            vk0 vk0Var5 = this.m0;
            jj2 jj2Var = vk0Var5.g;
            if (jj2Var == null) {
                jj2Var = new jj2(b, z);
                vk0Var5.g = jj2Var;
            }
            CancellationSignal cancellationSignal2 = (CancellationSignal) jj2Var.b;
            if (cancellationSignal2 == null) {
                cancellationSignal2 = hc1.b();
                jj2Var.b = cancellationSignal2;
            }
            ik0 ik0Var = new ik0((byte) 0);
            vk0 vk0Var6 = this.m0;
            d60 d60Var = vk0Var6.f;
            if (d60Var == null) {
                d60Var = new d60(new tk0(vk0Var6));
                vk0Var6.f = d60Var;
            }
            BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback = d60Var.a;
            if (biometricPrompt$AuthenticationCallback == null) {
                biometricPrompt$AuthenticationCallback = a60.a(d60Var.c);
                d60Var.a = biometricPrompt$AuthenticationCallback;
            }
            try {
                if (b2 == null) {
                    fk0.b(c2, cancellationSignal2, ik0Var, biometricPrompt$AuthenticationCallback);
                } else {
                    fk0.a(c2, b2, cancellationSignal2, ik0Var, biometricPrompt$AuthenticationCallback);
                }
                return;
            } catch (NullPointerException e) {
                Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", e);
                U(1, n != null ? n.getString(R.string.default_error_msg) : "");
                return;
            }
        }
        Context applicationContext = K().getApplicationContext();
        FingerprintManager c3 = ml4.c(applicationContext);
        if (c3 == null || !ml4.e(c3)) {
            i = 12;
        } else {
            FingerprintManager c4 = ml4.c(applicationContext);
            i = (c4 == null || !ml4.d(c4)) ? 11 : 0;
        }
        if (i != 0) {
            U(i, tte.a(applicationContext, i));
            return;
        }
        if (t()) {
            this.m0.u = true;
            String str5 = Build.MODEL;
            if (Build.VERSION.SDK_INT == 28 && str5 != null) {
                for (String str6 : applicationContext.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes)) {
                    if (str5.startsWith(str6)) {
                        break;
                    }
                }
            }
            this.l0.postDelayed(new bk0(this, (byte) 1), 500L);
            kl4 kl4Var = new kl4();
            ut4 p = p();
            kl4Var.y0 = false;
            kl4Var.z0 = true;
            se0 se0Var = new se0(p);
            se0Var.o = true;
            se0Var.f(0, kl4Var, "androidx.biometric.FingerprintDialogFragment");
            se0Var.e(false, true);
            vk0 vk0Var7 = this.m0;
            vk0Var7.j = (byte) 0;
            qk0 qk0Var = vk0Var7.e;
            if (qk0Var != null) {
                Cipher cipher = qk0Var.b;
                if (cipher != null) {
                    xo3Var = new xo3(cipher);
                } else {
                    Signature signature = qk0Var.a;
                    if (signature != null) {
                        xo3Var = new xo3(signature);
                    } else {
                        Mac mac = qk0Var.c;
                        if (mac != null) {
                            xo3Var = new xo3(mac);
                        } else if (Build.VERSION.SDK_INT >= 30 && qk0Var.d != null) {
                            Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
                        }
                    }
                }
            }
            vk0 vk0Var8 = this.m0;
            jj2 jj2Var2 = vk0Var8.g;
            if (jj2Var2 == null) {
                jj2Var2 = new jj2(b, z);
                vk0Var8.g = jj2Var2;
            }
            w41 w41Var = (w41) jj2Var2.c;
            if (w41Var == null) {
                w41Var = new w41((byte) 1);
                jj2Var2.c = w41Var;
            }
            vk0 vk0Var9 = this.m0;
            d60 d60Var2 = vk0Var9.f;
            if (d60Var2 == null) {
                d60Var2 = new d60(new tk0(vk0Var9));
                vk0Var9.f = d60Var2;
            }
            fid fidVar = d60Var2.b;
            if (fidVar == null) {
                fidVar = new fid(d60Var2, (byte) 7);
                d60Var2.b = fidVar;
            }
            try {
                synchronized (w41Var) {
                    if (((CancellationSignal) w41Var.c) == null) {
                        CancellationSignal cancellationSignal3 = new CancellationSignal();
                        w41Var.c = cancellationSignal3;
                        if (w41Var.b) {
                            cancellationSignal3.cancel();
                        }
                    }
                    cancellationSignal = (CancellationSignal) w41Var.c;
                }
                FingerprintManager c5 = ml4.c(applicationContext);
                if (c5 != null) {
                    ml4.a(c5, ml4.g(xo3Var), cancellationSignal, new ll4(fidVar));
                }
            } catch (NullPointerException e2) {
                Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e2);
                U(1, tte.a(applicationContext, 1));
            }
        }
    }

    @Override // qs4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        if (i == 1) {
            this.m0.m = false;
            if (i2 == -1) {
                W(new pk0(null, 1));
            } else {
                U(10, q(R.string.generic_error_user_canceled));
            }
        }
    }

    @Override // qs4
    public final void z(Bundle bundle) {
        super.z(bundle);
        if (k() == null) {
            return;
        }
        vk0 vk0Var = (vk0) new dk9(k()).k(vk0.class);
        this.m0 = vk0Var;
        qp7 qp7Var = vk0Var.p;
        if (qp7Var == null) {
            qp7Var = new qp7();
            vk0Var.p = qp7Var;
        }
        byte b = 0;
        qp7Var.d(this, new ck0(this, b));
        vk0 vk0Var2 = this.m0;
        qp7 qp7Var2 = vk0Var2.q;
        if (qp7Var2 == null) {
            qp7Var2 = new qp7();
            vk0Var2.q = qp7Var2;
        }
        qp7Var2.d(this, new dk0(this, b));
        vk0 vk0Var3 = this.m0;
        qp7 qp7Var3 = vk0Var3.r;
        if (qp7Var3 == null) {
            qp7Var3 = new qp7();
            vk0Var3.r = qp7Var3;
        }
        qp7Var3.d(this, new oo6(this));
        vk0 vk0Var4 = this.m0;
        qp7 qp7Var4 = vk0Var4.s;
        if (qp7Var4 == null) {
            qp7Var4 = new qp7();
            vk0Var4.s = qp7Var4;
        }
        qp7Var4.d(this, new fid(this, (byte) 9));
        vk0 vk0Var5 = this.m0;
        qp7 qp7Var5 = vk0Var5.t;
        if (qp7Var5 == null) {
            qp7Var5 = new qp7();
            vk0Var5.t = qp7Var5;
        }
        byte b2 = 1;
        qp7Var5.d(this, new ck0(this, b2));
        vk0 vk0Var6 = this.m0;
        qp7 qp7Var6 = vk0Var6.v;
        if (qp7Var6 == null) {
            qp7Var6 = new qp7();
            vk0Var6.v = qp7Var6;
        }
        qp7Var6.d(this, new dk0(this, b2));
    }
}
