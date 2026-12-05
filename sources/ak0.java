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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class ak0 extends is4 {
    public final Handler l0 = new Handler(Looper.getMainLooper());
    public lk0 m0;

    @Override // is4
    public final void H() {
        this.V = true;
        if (Build.VERSION.SDK_INT == 29 && t0e.b(this.m0.c())) {
            lk0 lk0Var = this.m0;
            lk0Var.o = true;
            this.l0.postDelayed(new zj0(lk0Var, (byte) 2), 250L);
        }
    }

    @Override // is4
    public final void I() {
        this.V = true;
        if (Build.VERSION.SDK_INT >= 29 || this.m0.m) {
            return;
        }
        ls4 k = k();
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
                    V(10, vse.a(n(), 10));
                }
            }
            lk0 lk0Var = this.m0;
            aj2 aj2Var = lk0Var.g;
            if (aj2Var == null) {
                aj2Var = new aj2((byte) 14, false);
                lk0Var.g = aj2Var;
            }
            CancellationSignal cancellationSignal = (CancellationSignal) aj2Var.b;
            if (cancellationSignal != null) {
                try {
                    xb1.a(cancellationSignal);
                } catch (NullPointerException e) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                aj2Var.b = null;
            }
            m41 m41Var = (m41) aj2Var.c;
            if (m41Var != null) {
                try {
                    m41Var.g();
                } catch (NullPointerException e2) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e2);
                }
                aj2Var.c = null;
            }
        }
    }

    public final void P() {
        this.m0.k = false;
        Q();
        if (!this.m0.m && t()) {
            ie0 ie0Var = new ie0(p());
            ie0Var.h(this);
            ie0Var.e(true, true);
        }
        Context n = n();
        if (n != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT != 29 || str == null) {
                return;
            }
            for (String str2 : n.getResources().getStringArray(R.array.delay_showing_prompt_models)) {
                if (str.equals(str2)) {
                    lk0 lk0Var = this.m0;
                    lk0Var.n = true;
                    this.l0.postDelayed(new zj0(lk0Var, (byte) 1), 600L);
                    return;
                }
            }
        }
    }

    public final void Q() {
        this.m0.k = false;
        if (t()) {
            lt4 p = p();
            el4 el4Var = (el4) p.D("androidx.biometric.FingerprintDialogFragment");
            if (el4Var != null) {
                if (el4Var.t()) {
                    el4Var.O(false);
                    return;
                }
                ie0 ie0Var = new ie0(p);
                ie0Var.h(el4Var);
                ie0Var.e(true, true);
            }
        }
    }

    public final boolean R() {
        return Build.VERSION.SDK_INT <= 28 && t0e.b(this.m0.c());
    }

    public final boolean S() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            ls4 k = k();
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
            return n == null || n.getPackageManager() == null || !v08.a(n.getPackageManager());
        }
        return true;
    }

    public final void T() {
        ls4 k = k();
        if (k == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a = z16.a(k);
        if (a == null) {
            U(12, q(R.string.generic_error_no_keyguard));
            return;
        }
        lk0 lk0Var = this.m0;
        hk0 hk0Var = lk0Var.d;
        String str = hk0Var != null ? hk0Var.a : null;
        lk0Var.getClass();
        hk0 hk0Var2 = this.m0.d;
        Intent a2 = uj0.a(a, str, hk0Var2 != null ? hk0Var2.b : null);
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
        lk0 lk0Var = this.m0;
        if (lk0Var.m) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
            return;
        }
        if (!lk0Var.l) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
            return;
        }
        lk0Var.l = false;
        Executor executor = lk0Var.b;
        if (executor == null) {
            executor = new yj0((byte) 1);
        }
        executor.execute(new qj0(this, i, charSequence, (byte) 0));
    }

    public final void W(fk0 fk0Var) {
        lk0 lk0Var = this.m0;
        if (lk0Var.l) {
            boolean z = false;
            lk0Var.l = false;
            Executor executor = lk0Var.b;
            if (executor == null) {
                executor = new yj0((byte) 1);
            }
            executor.execute(new yv4(this, fk0Var, z, (byte) 3));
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
        lk0 lk0Var = this.m0;
        do7 do7Var = lk0Var.y;
        if (do7Var == null) {
            do7Var = new do7();
            lk0Var.y = do7Var;
        }
        lk0.f(do7Var, charSequence);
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
        lk0 lk0Var = this.m0;
        lk0Var.k = true;
        lk0Var.l = true;
        byte b = 14;
        boolean z = false;
        String str = null;
        r5 = null;
        r5 = null;
        r5 = null;
        oo3 oo3Var = null;
        if (!S()) {
            BiometricPrompt.Builder d = vj0.d(K().getApplicationContext());
            lk0 lk0Var2 = this.m0;
            hk0 hk0Var = lk0Var2.d;
            String str2 = hk0Var != null ? hk0Var.a : null;
            lk0Var2.getClass();
            hk0 hk0Var2 = this.m0.d;
            String str3 = hk0Var2 != null ? hk0Var2.b : null;
            if (str2 != null) {
                vj0.g(d, str2);
            }
            if (str3 != null) {
                vj0.e(d, str3);
            }
            lk0 lk0Var3 = this.m0;
            String str4 = lk0Var3.i;
            if (str4 != null) {
                str = str4;
            } else {
                hk0 hk0Var3 = lk0Var3.d;
                if (hk0Var3 != null && (str = hk0Var3.c) == null) {
                    str = "";
                }
            }
            if (!TextUtils.isEmpty(str)) {
                Executor executor = this.m0.b;
                if (executor == null) {
                    executor = new yj0((byte) 1);
                }
                lk0 lk0Var4 = this.m0;
                kk0 kk0Var = lk0Var4.h;
                if (kk0Var == null) {
                    kk0Var = new kk0(lk0Var4);
                    lk0Var4.h = kk0Var;
                }
                vj0.f(d, str, executor, kk0Var);
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29) {
                hk0 hk0Var4 = this.m0.d;
                wj0.a(d, true);
            }
            int c = this.m0.c();
            if (i2 >= 30) {
                xj0.a(d, c);
            } else if (i2 >= 29) {
                wj0.b(d, t0e.b(c));
            }
            BiometricPrompt c2 = vj0.c(d);
            Context n = n();
            BiometricPrompt.CryptoObject b2 = hoe.b(this.m0.e);
            lk0 lk0Var5 = this.m0;
            aj2 aj2Var = lk0Var5.g;
            if (aj2Var == null) {
                aj2Var = new aj2(b, z);
                lk0Var5.g = aj2Var;
            }
            CancellationSignal cancellationSignal2 = (CancellationSignal) aj2Var.b;
            if (cancellationSignal2 == null) {
                cancellationSignal2 = xb1.b();
                aj2Var.b = cancellationSignal2;
            }
            yj0 yj0Var = new yj0((byte) 0);
            lk0 lk0Var6 = this.m0;
            t50 t50Var = lk0Var6.f;
            if (t50Var == null) {
                t50Var = new t50(new jk0(lk0Var6));
                lk0Var6.f = t50Var;
            }
            BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback = t50Var.a;
            if (biometricPrompt$AuthenticationCallback == null) {
                biometricPrompt$AuthenticationCallback = q50.a(t50Var.c);
                t50Var.a = biometricPrompt$AuthenticationCallback;
            }
            try {
                if (b2 == null) {
                    vj0.b(c2, cancellationSignal2, yj0Var, biometricPrompt$AuthenticationCallback);
                } else {
                    vj0.a(c2, b2, cancellationSignal2, yj0Var, biometricPrompt$AuthenticationCallback);
                }
                return;
            } catch (NullPointerException e) {
                Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", e);
                U(1, n != null ? n.getString(R.string.default_error_msg) : "");
                return;
            }
        }
        Context applicationContext = K().getApplicationContext();
        FingerprintManager c3 = gl4.c(applicationContext);
        if (c3 == null || !gl4.e(c3)) {
            i = 12;
        } else {
            FingerprintManager c4 = gl4.c(applicationContext);
            i = (c4 == null || !gl4.d(c4)) ? 11 : 0;
        }
        if (i != 0) {
            U(i, vse.a(applicationContext, i));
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
            this.l0.postDelayed(new rj0(this, (byte) 1), 500L);
            el4 el4Var = new el4();
            lt4 p = p();
            el4Var.y0 = false;
            el4Var.z0 = true;
            ie0 ie0Var = new ie0(p);
            ie0Var.o = true;
            ie0Var.f(0, el4Var, "androidx.biometric.FingerprintDialogFragment");
            ie0Var.e(false, true);
            lk0 lk0Var7 = this.m0;
            lk0Var7.j = (byte) 0;
            gk0 gk0Var = lk0Var7.e;
            if (gk0Var != null) {
                Cipher cipher = gk0Var.b;
                if (cipher != null) {
                    oo3Var = new oo3(cipher);
                } else {
                    Signature signature = gk0Var.a;
                    if (signature != null) {
                        oo3Var = new oo3(signature);
                    } else {
                        Mac mac = gk0Var.c;
                        if (mac != null) {
                            oo3Var = new oo3(mac);
                        } else if (Build.VERSION.SDK_INT >= 30 && gk0Var.d != null) {
                            Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
                        }
                    }
                }
            }
            lk0 lk0Var8 = this.m0;
            aj2 aj2Var2 = lk0Var8.g;
            if (aj2Var2 == null) {
                aj2Var2 = new aj2(b, z);
                lk0Var8.g = aj2Var2;
            }
            m41 m41Var = (m41) aj2Var2.c;
            if (m41Var == null) {
                m41Var = new m41((byte) 1);
                aj2Var2.c = m41Var;
            }
            lk0 lk0Var9 = this.m0;
            t50 t50Var2 = lk0Var9.f;
            if (t50Var2 == null) {
                t50Var2 = new t50(new jk0(lk0Var9));
                lk0Var9.f = t50Var2;
            }
            ghd ghdVar = t50Var2.b;
            if (ghdVar == null) {
                ghdVar = new ghd(t50Var2);
                t50Var2.b = ghdVar;
            }
            try {
                synchronized (m41Var) {
                    if (((CancellationSignal) m41Var.c) == null) {
                        CancellationSignal cancellationSignal3 = new CancellationSignal();
                        m41Var.c = cancellationSignal3;
                        if (m41Var.b) {
                            cancellationSignal3.cancel();
                        }
                    }
                    cancellationSignal = (CancellationSignal) m41Var.c;
                }
                FingerprintManager c5 = gl4.c(applicationContext);
                if (c5 != null) {
                    gl4.a(c5, gl4.g(oo3Var), cancellationSignal, new fl4(ghdVar));
                }
            } catch (NullPointerException e2) {
                Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e2);
                U(1, vse.a(applicationContext, 1));
            }
        }
    }

    @Override // is4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        if (i == 1) {
            this.m0.m = false;
            if (i2 == -1) {
                W(new fk0(null, 1));
            } else {
                U(10, q(R.string.generic_error_user_canceled));
            }
        }
    }

    @Override // is4
    public final void z(Bundle bundle) {
        super.z(bundle);
        if (k() == null) {
            return;
        }
        lk0 lk0Var = (lk0) new mc9(k()).j(lk0.class);
        this.m0 = lk0Var;
        do7 do7Var = lk0Var.p;
        if (do7Var == null) {
            do7Var = new do7();
            lk0Var.p = do7Var;
        }
        byte b = 0;
        do7Var.d(this, new sj0(this, b));
        lk0 lk0Var2 = this.m0;
        do7 do7Var2 = lk0Var2.q;
        if (do7Var2 == null) {
            do7Var2 = new do7();
            lk0Var2.q = do7Var2;
        }
        do7Var2.d(this, new tj0(this, b));
        lk0 lk0Var3 = this.m0;
        do7 do7Var3 = lk0Var3.r;
        if (do7Var3 == null) {
            do7Var3 = new do7();
            lk0Var3.r = do7Var3;
        }
        do7Var3.d(this, new ng9(this, (byte) 10));
        lk0 lk0Var4 = this.m0;
        do7 do7Var4 = lk0Var4.s;
        if (do7Var4 == null) {
            do7Var4 = new do7();
            lk0Var4.s = do7Var4;
        }
        do7Var4.d(this, new ghd(this));
        lk0 lk0Var5 = this.m0;
        do7 do7Var5 = lk0Var5.t;
        if (do7Var5 == null) {
            do7Var5 = new do7();
            lk0Var5.t = do7Var5;
        }
        byte b2 = 1;
        do7Var5.d(this, new sj0(this, b2));
        lk0 lk0Var6 = this.m0;
        do7 do7Var6 = lk0Var6.v;
        if (do7Var6 == null) {
            do7Var6 = new do7();
            lk0Var6.v = do7Var6;
        }
        do7Var6.d(this, new tj0(this, b2));
    }
}
