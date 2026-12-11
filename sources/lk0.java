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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class lk0 extends os4 {
    public final Handler l0 = new Handler(Looper.getMainLooper());
    public wk0 m0;

    @Override // os4
    public final void H() {
        this.V = true;
        if (Build.VERSION.SDK_INT == 29 && j1e.b(this.m0.c())) {
            wk0 wk0Var = this.m0;
            wk0Var.o = true;
            this.l0.postDelayed(new kk0(wk0Var, (byte) 2), 250L);
        }
    }

    @Override // os4
    public final void I() {
        this.V = true;
        if (Build.VERSION.SDK_INT >= 29 || this.m0.m) {
            return;
        }
        rs4 k = k();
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
                    V(10, lte.a(n(), 10));
                }
            }
            wk0 wk0Var = this.m0;
            jj2 jj2Var = wk0Var.g;
            if (jj2Var == null) {
                jj2Var = new jj2((byte) 13, false);
                wk0Var.g = jj2Var;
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
                    w41Var.g();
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
                    wk0 wk0Var = this.m0;
                    wk0Var.n = true;
                    this.l0.postDelayed(new kk0(wk0Var, (byte) 1), 600L);
                    return;
                }
            }
        }
    }

    public final void Q() {
        this.m0.k = false;
        if (t()) {
            st4 p = p();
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
        return Build.VERSION.SDK_INT <= 28 && j1e.b(this.m0.c());
    }

    public final boolean S() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            rs4 k = k();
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
            return n == null || n.getPackageManager() == null || !w18.a(n.getPackageManager());
        }
        return true;
    }

    public final void T() {
        rs4 k = k();
        if (k == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a = h36.a(k);
        if (a == null) {
            U(12, q(R.string.generic_error_no_keyguard));
            return;
        }
        wk0 wk0Var = this.m0;
        sk0 sk0Var = wk0Var.d;
        String str = sk0Var != null ? sk0Var.a : null;
        wk0Var.getClass();
        sk0 sk0Var2 = this.m0.d;
        Intent a2 = fk0.a(a, str, sk0Var2 != null ? sk0Var2.b : null);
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
        wk0 wk0Var = this.m0;
        if (wk0Var.m) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
            return;
        }
        if (!wk0Var.l) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
            return;
        }
        wk0Var.l = false;
        Executor executor = wk0Var.b;
        if (executor == null) {
            executor = new jk0((byte) 1);
        }
        executor.execute(new bk0(this, i, charSequence, (byte) 0));
    }

    public final void W(qk0 qk0Var) {
        wk0 wk0Var = this.m0;
        if (wk0Var.l) {
            boolean z = false;
            wk0Var.l = false;
            Executor executor = wk0Var.b;
            if (executor == null) {
                executor = new jk0((byte) 1);
            }
            executor.execute(new gw4(this, qk0Var, z, (byte) 3));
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
        wk0 wk0Var = this.m0;
        dp7 dp7Var = wk0Var.y;
        if (dp7Var == null) {
            dp7Var = new dp7();
            wk0Var.y = dp7Var;
        }
        wk0.f(dp7Var, charSequence);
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
        wk0 wk0Var = this.m0;
        wk0Var.k = true;
        wk0Var.l = true;
        byte b = 13;
        boolean z = false;
        String str = null;
        r5 = null;
        r5 = null;
        r5 = null;
        wo3 wo3Var = null;
        if (!S()) {
            BiometricPrompt.Builder d = gk0.d(K().getApplicationContext());
            wk0 wk0Var2 = this.m0;
            sk0 sk0Var = wk0Var2.d;
            String str2 = sk0Var != null ? sk0Var.a : null;
            wk0Var2.getClass();
            sk0 sk0Var2 = this.m0.d;
            String str3 = sk0Var2 != null ? sk0Var2.b : null;
            if (str2 != null) {
                gk0.g(d, str2);
            }
            if (str3 != null) {
                gk0.e(d, str3);
            }
            wk0 wk0Var3 = this.m0;
            String str4 = wk0Var3.i;
            if (str4 != null) {
                str = str4;
            } else {
                sk0 sk0Var3 = wk0Var3.d;
                if (sk0Var3 != null && (str = sk0Var3.c) == null) {
                    str = "";
                }
            }
            if (!TextUtils.isEmpty(str)) {
                Executor executor = this.m0.b;
                if (executor == null) {
                    executor = new jk0((byte) 1);
                }
                wk0 wk0Var4 = this.m0;
                vk0 vk0Var = wk0Var4.h;
                if (vk0Var == null) {
                    vk0Var = new vk0(wk0Var4);
                    wk0Var4.h = vk0Var;
                }
                gk0.f(d, str, executor, vk0Var);
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29) {
                sk0 sk0Var4 = this.m0.d;
                hk0.a(d, true);
            }
            int c = this.m0.c();
            if (i2 >= 30) {
                ik0.a(d, c);
            } else if (i2 >= 29) {
                hk0.b(d, j1e.b(c));
            }
            BiometricPrompt c2 = gk0.c(d);
            Context n = n();
            BiometricPrompt.CryptoObject b2 = yoe.b(this.m0.e);
            wk0 wk0Var5 = this.m0;
            jj2 jj2Var = wk0Var5.g;
            if (jj2Var == null) {
                jj2Var = new jj2(b, z);
                wk0Var5.g = jj2Var;
            }
            CancellationSignal cancellationSignal2 = (CancellationSignal) jj2Var.b;
            if (cancellationSignal2 == null) {
                cancellationSignal2 = hc1.b();
                jj2Var.b = cancellationSignal2;
            }
            jk0 jk0Var = new jk0((byte) 0);
            wk0 wk0Var6 = this.m0;
            d60 d60Var = wk0Var6.f;
            if (d60Var == null) {
                d60Var = new d60(new uk0(wk0Var6));
                wk0Var6.f = d60Var;
            }
            BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback = d60Var.a;
            if (biometricPrompt$AuthenticationCallback == null) {
                biometricPrompt$AuthenticationCallback = a60.a(d60Var.c);
                d60Var.a = biometricPrompt$AuthenticationCallback;
            }
            try {
                if (b2 == null) {
                    gk0.b(c2, cancellationSignal2, jk0Var, biometricPrompt$AuthenticationCallback);
                } else {
                    gk0.a(c2, b2, cancellationSignal2, jk0Var, biometricPrompt$AuthenticationCallback);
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
            U(i, lte.a(applicationContext, i));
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
            this.l0.postDelayed(new ck0(this, (byte) 1), 500L);
            kl4 kl4Var = new kl4();
            st4 p = p();
            kl4Var.y0 = false;
            kl4Var.z0 = true;
            se0 se0Var = new se0(p);
            se0Var.o = true;
            se0Var.f(0, kl4Var, "androidx.biometric.FingerprintDialogFragment");
            se0Var.e(false, true);
            wk0 wk0Var7 = this.m0;
            wk0Var7.j = (byte) 0;
            rk0 rk0Var = wk0Var7.e;
            if (rk0Var != null) {
                Cipher cipher = rk0Var.b;
                if (cipher != null) {
                    wo3Var = new wo3(cipher);
                } else {
                    Signature signature = rk0Var.a;
                    if (signature != null) {
                        wo3Var = new wo3(signature);
                    } else {
                        Mac mac = rk0Var.c;
                        if (mac != null) {
                            wo3Var = new wo3(mac);
                        } else if (Build.VERSION.SDK_INT >= 30 && rk0Var.d != null) {
                            Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
                        }
                    }
                }
            }
            wk0 wk0Var8 = this.m0;
            jj2 jj2Var2 = wk0Var8.g;
            if (jj2Var2 == null) {
                jj2Var2 = new jj2(b, z);
                wk0Var8.g = jj2Var2;
            }
            w41 w41Var = (w41) jj2Var2.c;
            if (w41Var == null) {
                w41Var = new w41((byte) 1);
                jj2Var2.c = w41Var;
            }
            wk0 wk0Var9 = this.m0;
            d60 d60Var2 = wk0Var9.f;
            if (d60Var2 == null) {
                d60Var2 = new d60(new uk0(wk0Var9));
                wk0Var9.f = d60Var2;
            }
            xhd xhdVar = d60Var2.b;
            if (xhdVar == null) {
                xhdVar = new xhd(d60Var2);
                d60Var2.b = xhdVar;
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
                    ml4.a(c5, ml4.g(wo3Var), cancellationSignal, new ll4(xhdVar));
                }
            } catch (NullPointerException e2) {
                Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e2);
                U(1, lte.a(applicationContext, 1));
            }
        }
    }

    @Override // os4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        if (i == 1) {
            this.m0.m = false;
            if (i2 == -1) {
                W(new qk0(null, 1));
            } else {
                U(10, q(R.string.generic_error_user_canceled));
            }
        }
    }

    @Override // os4
    public final void z(Bundle bundle) {
        super.z(bundle);
        if (k() == null) {
            return;
        }
        wk0 wk0Var = (wk0) new uj9(k()).k(wk0.class);
        this.m0 = wk0Var;
        dp7 dp7Var = wk0Var.p;
        if (dp7Var == null) {
            dp7Var = new dp7();
            wk0Var.p = dp7Var;
        }
        byte b = 0;
        dp7Var.d(this, new dk0(this, b));
        wk0 wk0Var2 = this.m0;
        dp7 dp7Var2 = wk0Var2.q;
        if (dp7Var2 == null) {
            dp7Var2 = new dp7();
            wk0Var2.q = dp7Var2;
        }
        dp7Var2.d(this, new ek0(this, b));
        wk0 wk0Var3 = this.m0;
        dp7 dp7Var3 = wk0Var3.r;
        if (dp7Var3 == null) {
            dp7Var3 = new dp7();
            wk0Var3.r = dp7Var3;
        }
        dp7Var3.d(this, new xhd(this));
        wk0 wk0Var4 = this.m0;
        dp7 dp7Var4 = wk0Var4.s;
        if (dp7Var4 == null) {
            dp7Var4 = new dp7();
            wk0Var4.s = dp7Var4;
        }
        dp7Var4.d(this, new ou9((Object) this, (byte) 11));
        wk0 wk0Var5 = this.m0;
        dp7 dp7Var5 = wk0Var5.t;
        if (dp7Var5 == null) {
            dp7Var5 = new dp7();
            wk0Var5.t = dp7Var5;
        }
        byte b2 = 1;
        dp7Var5.d(this, new dk0(this, b2));
        wk0 wk0Var6 = this.m0;
        dp7 dp7Var6 = wk0Var6.v;
        if (dp7Var6 == null) {
            dp7Var6 = new dp7();
            wk0Var6.v = dp7Var6;
        }
        dp7Var6.d(this, new ek0(this, b2));
    }
}
