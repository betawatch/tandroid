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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class ak0 extends as4 {
    public final Handler l0 = new Handler(Looper.getMainLooper());
    public lk0 m0;

    @Override // as4
    public final void H() {
        this.V = true;
        if (Build.VERSION.SDK_INT == 29 && dzd.b(this.m0.c())) {
            lk0 lk0Var = this.m0;
            lk0Var.o = true;
            this.l0.postDelayed(new zj0(lk0Var, (byte) 2), 250L);
        }
    }

    @Override // as4
    public final void I() {
        this.V = true;
        if (Build.VERSION.SDK_INT >= 29 || this.m0.m) {
            return;
        }
        ds4 k = k();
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
                    V(10, fre.a(n(), 10));
                }
            }
            lk0 lk0Var = this.m0;
            bj2 bj2Var = lk0Var.g;
            if (bj2Var == null) {
                bj2Var = new bj2((byte) 14, false);
                lk0Var.g = bj2Var;
            }
            CancellationSignal cancellationSignal = (CancellationSignal) bj2Var.b;
            if (cancellationSignal != null) {
                try {
                    xb1.a(cancellationSignal);
                } catch (NullPointerException e) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                bj2Var.b = null;
            }
            m41 m41Var = (m41) bj2Var.c;
            if (m41Var != null) {
                try {
                    m41Var.g();
                } catch (NullPointerException e2) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e2);
                }
                bj2Var.c = null;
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
            dt4 p = p();
            uk4 uk4Var = (uk4) p.D("androidx.biometric.FingerprintDialogFragment");
            if (uk4Var != null) {
                if (uk4Var.t()) {
                    uk4Var.O(false);
                    return;
                }
                ie0 ie0Var = new ie0(p);
                ie0Var.h(uk4Var);
                ie0Var.e(true, true);
            }
        }
    }

    public final boolean R() {
        return Build.VERSION.SDK_INT <= 28 && dzd.b(this.m0.c());
    }

    public final boolean S() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            ds4 k = k();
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
            return n == null || n.getPackageManager() == null || !oz7.a(n.getPackageManager());
        }
        return true;
    }

    public final void T() {
        ds4 k = k();
        if (k == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a = q16.a(k);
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
            executor.execute(new qv4(this, fk0Var, z, (byte) 3));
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
        sn7 sn7Var = lk0Var.y;
        if (sn7Var == null) {
            sn7Var = new sn7();
            lk0Var.y = sn7Var;
        }
        lk0.f(sn7Var, charSequence);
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
                wj0.b(d, dzd.b(c));
            }
            BiometricPrompt c2 = vj0.c(d);
            Context n = n();
            BiometricPrompt.CryptoObject b2 = sme.b(this.m0.e);
            lk0 lk0Var5 = this.m0;
            bj2 bj2Var = lk0Var5.g;
            if (bj2Var == null) {
                bj2Var = new bj2(b, z);
                lk0Var5.g = bj2Var;
            }
            CancellationSignal cancellationSignal2 = (CancellationSignal) bj2Var.b;
            if (cancellationSignal2 == null) {
                cancellationSignal2 = xb1.b();
                bj2Var.b = cancellationSignal2;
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
        FingerprintManager c3 = wk4.c(applicationContext);
        if (c3 == null || !wk4.e(c3)) {
            i = 12;
        } else {
            FingerprintManager c4 = wk4.c(applicationContext);
            i = (c4 == null || !wk4.d(c4)) ? 11 : 0;
        }
        if (i != 0) {
            U(i, fre.a(applicationContext, i));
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
            uk4 uk4Var = new uk4();
            dt4 p = p();
            uk4Var.y0 = false;
            uk4Var.z0 = true;
            ie0 ie0Var = new ie0(p);
            ie0Var.o = true;
            ie0Var.f(0, uk4Var, "androidx.biometric.FingerprintDialogFragment");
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
            bj2 bj2Var2 = lk0Var8.g;
            if (bj2Var2 == null) {
                bj2Var2 = new bj2(b, z);
                lk0Var8.g = bj2Var2;
            }
            m41 m41Var = (m41) bj2Var2.c;
            if (m41Var == null) {
                m41Var = new m41((byte) 1);
                bj2Var2.c = m41Var;
            }
            lk0 lk0Var9 = this.m0;
            t50 t50Var2 = lk0Var9.f;
            if (t50Var2 == null) {
                t50Var2 = new t50(new jk0(lk0Var9));
                lk0Var9.f = t50Var2;
            }
            rfd rfdVar = t50Var2.b;
            if (rfdVar == null) {
                rfdVar = new rfd(t50Var2);
                t50Var2.b = rfdVar;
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
                FingerprintManager c5 = wk4.c(applicationContext);
                if (c5 != null) {
                    wk4.a(c5, wk4.g(oo3Var), cancellationSignal, new vk4(rfdVar));
                }
            } catch (NullPointerException e2) {
                Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e2);
                U(1, fre.a(applicationContext, 1));
            }
        }
    }

    @Override // as4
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

    @Override // as4
    public final void z(Bundle bundle) {
        super.z(bundle);
        if (k() == null) {
            return;
        }
        lk0 lk0Var = (lk0) new yc9(k()).m(lk0.class);
        this.m0 = lk0Var;
        sn7 sn7Var = lk0Var.p;
        if (sn7Var == null) {
            sn7Var = new sn7();
            lk0Var.p = sn7Var;
        }
        byte b = 0;
        sn7Var.d(this, new sj0(this, b));
        lk0 lk0Var2 = this.m0;
        sn7 sn7Var2 = lk0Var2.q;
        if (sn7Var2 == null) {
            sn7Var2 = new sn7();
            lk0Var2.q = sn7Var2;
        }
        sn7Var2.d(this, new tj0(this, b));
        lk0 lk0Var3 = this.m0;
        sn7 sn7Var3 = lk0Var3.r;
        if (sn7Var3 == null) {
            sn7Var3 = new sn7();
            lk0Var3.r = sn7Var3;
        }
        sn7Var3.d(this, new if9(this, (byte) 9));
        lk0 lk0Var4 = this.m0;
        sn7 sn7Var4 = lk0Var4.s;
        if (sn7Var4 == null) {
            sn7Var4 = new sn7();
            lk0Var4.s = sn7Var4;
        }
        sn7Var4.d(this, new rfd(this));
        lk0 lk0Var5 = this.m0;
        sn7 sn7Var5 = lk0Var5.t;
        if (sn7Var5 == null) {
            sn7Var5 = new sn7();
            lk0Var5.t = sn7Var5;
        }
        byte b2 = 1;
        sn7Var5.d(this, new sj0(this, b2));
        lk0 lk0Var6 = this.m0;
        sn7 sn7Var6 = lk0Var6.v;
        if (sn7Var6 == null) {
            sn7Var6 = new sn7();
            lk0Var6.v = sn7Var6;
        }
        sn7Var6.d(this, new tj0(this, b2));
    }
}
