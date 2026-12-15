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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class lk0 extends et4 {
    public final Handler l0 = new Handler(Looper.getMainLooper());
    public wk0 m0;

    @Override // et4
    public final void H() {
        this.V = true;
        if (Build.VERSION.SDK_INT == 29 && n3e.b(this.m0.c())) {
            wk0 wk0Var = this.m0;
            wk0Var.o = true;
            this.l0.postDelayed(new kk0(wk0Var, (byte) 2), 250L);
        }
    }

    @Override // et4
    public final void I() {
        this.V = true;
        if (Build.VERSION.SDK_INT >= 29 || this.m0.m) {
            return;
        }
        ht4 k = k();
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
                    V(10, rve.a(n(), 10));
                }
            }
            wk0 wk0Var = this.m0;
            vj2 vj2Var = wk0Var.g;
            if (vj2Var == null) {
                vj2Var = new vj2((byte) 13, false);
                wk0Var.g = vj2Var;
            }
            CancellationSignal cancellationSignal = (CancellationSignal) vj2Var.b;
            if (cancellationSignal != null) {
                try {
                    kc1.a(cancellationSignal);
                } catch (NullPointerException e) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                vj2Var.b = null;
            }
            w41 w41Var = (w41) vj2Var.c;
            if (w41Var != null) {
                try {
                    w41Var.g();
                } catch (NullPointerException e2) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e2);
                }
                vj2Var.c = null;
            }
        }
    }

    public final void P() {
        this.m0.k = false;
        Q();
        if (!this.m0.m && t()) {
            te0 te0Var = new te0(p());
            te0Var.h(this);
            te0Var.e(true, true);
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
            iu4 p = p();
            bm4 bm4Var = (bm4) p.D("androidx.biometric.FingerprintDialogFragment");
            if (bm4Var != null) {
                if (bm4Var.t()) {
                    bm4Var.O(false);
                    return;
                }
                te0 te0Var = new te0(p);
                te0Var.h(bm4Var);
                te0Var.e(true, true);
            }
        }
    }

    public final boolean R() {
        return Build.VERSION.SDK_INT <= 28 && n3e.b(this.m0.c());
    }

    public final boolean S() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            ht4 k = k();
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
            return n == null || n.getPackageManager() == null || !d38.a(n.getPackageManager());
        }
        return true;
    }

    public final void T() {
        ht4 k = k();
        if (k == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a = g46.a(k);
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
            executor.execute(new ww4(this, qk0Var, z, (byte) 3));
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
        dq7 dq7Var = wk0Var.y;
        if (dq7Var == null) {
            dq7Var = new dq7();
            wk0Var.y = dq7Var;
        }
        wk0.f(dq7Var, charSequence);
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
        lp3 lp3Var = null;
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
                hk0.b(d, n3e.b(c));
            }
            BiometricPrompt c2 = gk0.c(d);
            Context n = n();
            BiometricPrompt.CryptoObject b2 = nre.b(this.m0.e);
            wk0 wk0Var5 = this.m0;
            vj2 vj2Var = wk0Var5.g;
            if (vj2Var == null) {
                vj2Var = new vj2(b, z);
                wk0Var5.g = vj2Var;
            }
            CancellationSignal cancellationSignal2 = (CancellationSignal) vj2Var.b;
            if (cancellationSignal2 == null) {
                cancellationSignal2 = kc1.b();
                vj2Var.b = cancellationSignal2;
            }
            jk0 jk0Var = new jk0((byte) 0);
            wk0 wk0Var6 = this.m0;
            e60 e60Var = wk0Var6.f;
            if (e60Var == null) {
                e60Var = new e60(new uk0(wk0Var6));
                wk0Var6.f = e60Var;
            }
            BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback = e60Var.a;
            if (biometricPrompt$AuthenticationCallback == null) {
                biometricPrompt$AuthenticationCallback = b60.a(e60Var.c);
                e60Var.a = biometricPrompt$AuthenticationCallback;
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
        FingerprintManager c3 = dm4.c(applicationContext);
        if (c3 == null || !dm4.e(c3)) {
            i = 12;
        } else {
            FingerprintManager c4 = dm4.c(applicationContext);
            i = (c4 == null || !dm4.d(c4)) ? 11 : 0;
        }
        if (i != 0) {
            U(i, rve.a(applicationContext, i));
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
            bm4 bm4Var = new bm4();
            iu4 p = p();
            bm4Var.y0 = false;
            bm4Var.z0 = true;
            te0 te0Var = new te0(p);
            te0Var.o = true;
            te0Var.f(0, bm4Var, "androidx.biometric.FingerprintDialogFragment");
            te0Var.e(false, true);
            wk0 wk0Var7 = this.m0;
            wk0Var7.j = (byte) 0;
            rk0 rk0Var = wk0Var7.e;
            if (rk0Var != null) {
                Cipher cipher = rk0Var.b;
                if (cipher != null) {
                    lp3Var = new lp3(cipher);
                } else {
                    Signature signature = rk0Var.a;
                    if (signature != null) {
                        lp3Var = new lp3(signature);
                    } else {
                        Mac mac = rk0Var.c;
                        if (mac != null) {
                            lp3Var = new lp3(mac);
                        } else if (Build.VERSION.SDK_INT >= 30 && rk0Var.d != null) {
                            Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
                        }
                    }
                }
            }
            wk0 wk0Var8 = this.m0;
            vj2 vj2Var2 = wk0Var8.g;
            if (vj2Var2 == null) {
                vj2Var2 = new vj2(b, z);
                wk0Var8.g = vj2Var2;
            }
            w41 w41Var = (w41) vj2Var2.c;
            if (w41Var == null) {
                w41Var = new w41((byte) 1);
                vj2Var2.c = w41Var;
            }
            wk0 wk0Var9 = this.m0;
            e60 e60Var2 = wk0Var9.f;
            if (e60Var2 == null) {
                e60Var2 = new e60(new uk0(wk0Var9));
                wk0Var9.f = e60Var2;
            }
            ckd ckdVar = e60Var2.b;
            if (ckdVar == null) {
                ckdVar = new ckd(e60Var2);
                e60Var2.b = ckdVar;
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
                FingerprintManager c5 = dm4.c(applicationContext);
                if (c5 != null) {
                    dm4.a(c5, dm4.g(lp3Var), cancellationSignal, new cm4(ckdVar));
                }
            } catch (NullPointerException e2) {
                Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e2);
                U(1, rve.a(applicationContext, 1));
            }
        }
    }

    @Override // et4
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

    @Override // et4
    public final void z(Bundle bundle) {
        super.z(bundle);
        if (k() == null) {
            return;
        }
        wk0 wk0Var = (wk0) new lx8(k()).g(wk0.class);
        this.m0 = wk0Var;
        dq7 dq7Var = wk0Var.p;
        if (dq7Var == null) {
            dq7Var = new dq7();
            wk0Var.p = dq7Var;
        }
        byte b = 0;
        dq7Var.d(this, new dk0(this, b));
        wk0 wk0Var2 = this.m0;
        dq7 dq7Var2 = wk0Var2.q;
        if (dq7Var2 == null) {
            dq7Var2 = new dq7();
            wk0Var2.q = dq7Var2;
        }
        dq7Var2.d(this, new ek0(this, b));
        wk0 wk0Var3 = this.m0;
        dq7 dq7Var3 = wk0Var3.r;
        if (dq7Var3 == null) {
            dq7Var3 = new dq7();
            wk0Var3.r = dq7Var3;
        }
        dq7Var3.d(this, new ckd(this));
        wk0 wk0Var4 = this.m0;
        dq7 dq7Var4 = wk0Var4.s;
        if (dq7Var4 == null) {
            dq7Var4 = new dq7();
            wk0Var4.s = dq7Var4;
        }
        dq7Var4.d(this, new zv9((Object) this, (byte) 10));
        wk0 wk0Var5 = this.m0;
        dq7 dq7Var5 = wk0Var5.t;
        if (dq7Var5 == null) {
            dq7Var5 = new dq7();
            wk0Var5.t = dq7Var5;
        }
        byte b2 = 1;
        dq7Var5.d(this, new dk0(this, b2));
        wk0 wk0Var6 = this.m0;
        dq7 dq7Var6 = wk0Var6.v;
        if (dq7Var6 == null) {
            dq7Var6 = new dq7();
            wk0Var6.v = dq7Var6;
        }
        dq7Var6.d(this, new ek0(this, b2));
    }
}
