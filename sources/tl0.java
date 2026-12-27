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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class tl0 extends yx4 {
    public final Handler o0 = new Handler(Looper.getMainLooper());
    public em0 p0;

    @Override // yx4
    public final void H() {
        this.Y = true;
        if (Build.VERSION.SDK_INT == 29 && b0g.b(this.p0.c())) {
            em0 em0Var = this.p0;
            em0Var.o = true;
            this.o0.postDelayed(new sl0(em0Var, (byte) 2), 250L);
        }
    }

    @Override // yx4
    public final void I() {
        this.Y = true;
        if (Build.VERSION.SDK_INT >= 29 || this.p0.m) {
            return;
        }
        by4 k = k();
        if (k == null || !k.isChangingConfigurations()) {
            O(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O(int i) {
        if (i == 3 || !this.p0.o) {
            if (S()) {
                this.p0.j = i;
                if (i == 1) {
                    V(10, osg.a(n(), 10));
                }
            }
            em0 em0Var = this.p0;
            sl2 sl2Var = em0Var.g;
            if (sl2Var == null) {
                sl2Var = new sl2((byte) 13, false);
                em0Var.g = sl2Var;
            }
            CancellationSignal cancellationSignal = (CancellationSignal) sl2Var.b;
            if (cancellationSignal != null) {
                try {
                    ud1.a(cancellationSignal);
                } catch (NullPointerException e) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                sl2Var.b = null;
            }
            h61 h61Var = (h61) sl2Var.c;
            if (h61Var != null) {
                try {
                    h61Var.g();
                } catch (NullPointerException e2) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e2);
                }
                sl2Var.c = null;
            }
        }
    }

    public final void P() {
        this.p0.k = false;
        Q();
        if (!this.p0.m && t()) {
            cg0 cg0Var = new cg0(p());
            cg0Var.h(this);
            cg0Var.e(true, true);
        }
        Context n = n();
        if (n != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT != 29 || str == null) {
                return;
            }
            for (String str2 : n.getResources().getStringArray(R.array.delay_showing_prompt_models)) {
                if (str.equals(str2)) {
                    em0 em0Var = this.p0;
                    em0Var.n = true;
                    this.o0.postDelayed(new sl0(em0Var, (byte) 1), 600L);
                    return;
                }
            }
        }
    }

    public final void Q() {
        this.p0.k = false;
        if (t()) {
            bz4 p = p();
            pq4 pq4Var = (pq4) p.D("androidx.biometric.FingerprintDialogFragment");
            if (pq4Var != null) {
                if (pq4Var.t()) {
                    pq4Var.O(false);
                    return;
                }
                cg0 cg0Var = new cg0(p);
                cg0Var.h(pq4Var);
                cg0Var.e(true, true);
            }
        }
    }

    public final boolean R() {
        return Build.VERSION.SDK_INT <= 28 && b0g.b(this.p0.c());
    }

    public final boolean S() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            by4 k = k();
            if (k != null && this.p0.e != null) {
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
            return n == null || n.getPackageManager() == null || !eb8.a(n.getPackageManager());
        }
        return true;
    }

    public final void T() {
        by4 k = k();
        if (k == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a = ma6.a(k);
        if (a == null) {
            U(12, q(R.string.generic_error_no_keyguard));
            return;
        }
        em0 em0Var = this.p0;
        am0 am0Var = em0Var.d;
        String str = am0Var != null ? am0Var.a : null;
        em0Var.getClass();
        am0 am0Var2 = this.p0.d;
        Intent a2 = nl0.a(a, str, am0Var2 != null ? am0Var2.b : null);
        if (a2 == null) {
            U(14, q(R.string.generic_error_no_device_credential));
            return;
        }
        this.p0.m = true;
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
        em0 em0Var = this.p0;
        if (em0Var.m) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
            return;
        }
        if (!em0Var.l) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
            return;
        }
        em0Var.l = false;
        Executor executor = em0Var.b;
        if (executor == null) {
            executor = new rl0((byte) 1);
        }
        executor.execute(new jl0(this, i, charSequence, (byte) 0));
    }

    public final void W(yl0 yl0Var) {
        em0 em0Var = this.p0;
        if (em0Var.l) {
            boolean z = false;
            em0Var.l = false;
            Executor executor = em0Var.b;
            if (executor == null) {
                executor = new rl0((byte) 1);
            }
            executor.execute(new z15((Object) this, (Object) yl0Var, z, (byte) 3));
        } else {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        }
        P();
    }

    public final void X(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = q(R.string.default_error_msg);
        }
        this.p0.d(2);
        em0 em0Var = this.p0;
        lx7 lx7Var = em0Var.y;
        if (lx7Var == null) {
            lx7Var = new lx7();
            em0Var.y = lx7Var;
        }
        em0.f(lx7Var, charSequence);
    }

    public final void Y() {
        int i;
        CancellationSignal cancellationSignal;
        if (this.p0.k) {
            return;
        }
        if (n() == null) {
            Log.w("BiometricFragment", "Not showing biometric prompt. Context is null.");
            return;
        }
        em0 em0Var = this.p0;
        byte b = 1;
        em0Var.k = true;
        em0Var.l = true;
        byte b2 = 13;
        boolean z = false;
        String str = null;
        r5 = null;
        r5 = null;
        r5 = null;
        t63 t63Var = null;
        if (!S()) {
            BiometricPrompt.Builder d = ol0.d(K().getApplicationContext());
            em0 em0Var2 = this.p0;
            am0 am0Var = em0Var2.d;
            String str2 = am0Var != null ? am0Var.a : null;
            em0Var2.getClass();
            am0 am0Var2 = this.p0.d;
            String str3 = am0Var2 != null ? am0Var2.b : null;
            if (str2 != null) {
                ol0.g(d, str2);
            }
            if (str3 != null) {
                ol0.e(d, str3);
            }
            em0 em0Var3 = this.p0;
            String str4 = em0Var3.i;
            if (str4 != null) {
                str = str4;
            } else {
                am0 am0Var3 = em0Var3.d;
                if (am0Var3 != null && (str = am0Var3.c) == null) {
                    str = "";
                }
            }
            if (!TextUtils.isEmpty(str)) {
                Executor executor = this.p0.b;
                if (executor == null) {
                    executor = new rl0((byte) 1);
                }
                em0 em0Var4 = this.p0;
                dm0 dm0Var = em0Var4.h;
                if (dm0Var == null) {
                    dm0Var = new dm0(em0Var4);
                    em0Var4.h = dm0Var;
                }
                ol0.f(d, str, executor, dm0Var);
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29) {
                am0 am0Var4 = this.p0.d;
                pl0.a(d, true);
            }
            int c = this.p0.c();
            if (i2 >= 30) {
                ql0.a(d, c);
            } else if (i2 >= 29) {
                pl0.b(d, b0g.b(c));
            }
            BiometricPrompt c2 = ol0.c(d);
            Context n = n();
            BiometricPrompt.CryptoObject b3 = cpg.b(this.p0.e);
            em0 em0Var5 = this.p0;
            sl2 sl2Var = em0Var5.g;
            if (sl2Var == null) {
                sl2Var = new sl2(b2, z);
                em0Var5.g = sl2Var;
            }
            CancellationSignal cancellationSignal2 = (CancellationSignal) sl2Var.b;
            if (cancellationSignal2 == null) {
                cancellationSignal2 = ud1.b();
                sl2Var.b = cancellationSignal2;
            }
            rl0 rl0Var = new rl0((byte) 0);
            em0 em0Var6 = this.p0;
            n70 n70Var = em0Var6.f;
            if (n70Var == null) {
                n70Var = new n70(new cm0(em0Var6));
                em0Var6.f = n70Var;
            }
            BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback = n70Var.a;
            if (biometricPrompt$AuthenticationCallback == null) {
                biometricPrompt$AuthenticationCallback = k70.a(n70Var.c);
                n70Var.a = biometricPrompt$AuthenticationCallback;
            }
            try {
                if (b3 == null) {
                    ol0.b(c2, cancellationSignal2, rl0Var, biometricPrompt$AuthenticationCallback);
                } else {
                    ol0.a(c2, b3, cancellationSignal2, rl0Var, biometricPrompt$AuthenticationCallback);
                }
                return;
            } catch (NullPointerException e) {
                Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", e);
                U(1, n != null ? n.getString(R.string.default_error_msg) : "");
                return;
            }
        }
        Context applicationContext = K().getApplicationContext();
        FingerprintManager c3 = rq4.c(applicationContext);
        if (c3 == null || !rq4.e(c3)) {
            i = 12;
        } else {
            FingerprintManager c4 = rq4.c(applicationContext);
            i = (c4 == null || !rq4.d(c4)) ? 11 : 0;
        }
        if (i != 0) {
            U(i, osg.a(applicationContext, i));
            return;
        }
        if (t()) {
            this.p0.u = true;
            String str5 = Build.MODEL;
            if (Build.VERSION.SDK_INT == 28 && str5 != null) {
                for (String str6 : applicationContext.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes)) {
                    if (str5.startsWith(str6)) {
                        break;
                    }
                }
            }
            this.o0.postDelayed(new kl0(this, (byte) 1), 500L);
            pq4 pq4Var = new pq4();
            bz4 p = p();
            pq4Var.B0 = false;
            pq4Var.C0 = true;
            cg0 cg0Var = new cg0(p);
            cg0Var.o = true;
            cg0Var.f(0, pq4Var, "androidx.biometric.FingerprintDialogFragment");
            cg0Var.e(false, true);
            em0 em0Var7 = this.p0;
            em0Var7.j = (byte) 0;
            zl0 zl0Var = em0Var7.e;
            if (zl0Var != null) {
                Cipher cipher = zl0Var.b;
                if (cipher != null) {
                    t63Var = new t63(cipher);
                } else {
                    Signature signature = zl0Var.a;
                    if (signature != null) {
                        t63Var = new t63(signature);
                    } else {
                        Mac mac = zl0Var.c;
                        if (mac != null) {
                            t63Var = new t63(mac);
                        } else if (Build.VERSION.SDK_INT >= 30 && zl0Var.d != null) {
                            Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
                        }
                    }
                }
            }
            em0 em0Var8 = this.p0;
            sl2 sl2Var2 = em0Var8.g;
            if (sl2Var2 == null) {
                sl2Var2 = new sl2(b2, z);
                em0Var8.g = sl2Var2;
            }
            h61 h61Var = (h61) sl2Var2.c;
            if (h61Var == null) {
                h61Var = new h61(b);
                sl2Var2.c = h61Var;
            }
            em0 em0Var9 = this.p0;
            n70 n70Var2 = em0Var9.f;
            if (n70Var2 == null) {
                n70Var2 = new n70(new cm0(em0Var9));
                em0Var9.f = n70Var2;
            }
            mgf mgfVar = n70Var2.b;
            if (mgfVar == null) {
                mgfVar = new mgf((Object) n70Var2, (byte) 8);
                n70Var2.b = mgfVar;
            }
            try {
                synchronized (h61Var) {
                    if (((CancellationSignal) h61Var.c) == null) {
                        CancellationSignal cancellationSignal3 = new CancellationSignal();
                        h61Var.c = cancellationSignal3;
                        if (h61Var.b) {
                            cancellationSignal3.cancel();
                        }
                    }
                    cancellationSignal = (CancellationSignal) h61Var.c;
                }
                FingerprintManager c5 = rq4.c(applicationContext);
                if (c5 != null) {
                    rq4.a(c5, rq4.g(t63Var), cancellationSignal, new qq4(mgfVar));
                }
            } catch (NullPointerException e2) {
                Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e2);
                U(1, osg.a(applicationContext, 1));
            }
        }
    }

    @Override // yx4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        if (i == 1) {
            this.p0.m = false;
            if (i2 == -1) {
                W(new yl0(null, 1));
            } else {
                U(10, q(R.string.generic_error_user_canceled));
            }
        }
    }

    @Override // yx4
    public final void z(Bundle bundle) {
        super.z(bundle);
        if (k() == null) {
            return;
        }
        em0 em0Var = (em0) new qs8(k()).V0(em0.class);
        this.p0 = em0Var;
        lx7 lx7Var = em0Var.p;
        if (lx7Var == null) {
            lx7Var = new lx7();
            em0Var.p = lx7Var;
        }
        byte b = 0;
        lx7Var.d(this, new ll0(this, b));
        em0 em0Var2 = this.p0;
        lx7 lx7Var2 = em0Var2.q;
        if (lx7Var2 == null) {
            lx7Var2 = new lx7();
            em0Var2.q = lx7Var2;
        }
        lx7Var2.d(this, new ml0(this, b));
        em0 em0Var3 = this.p0;
        lx7 lx7Var3 = em0Var3.r;
        if (lx7Var3 == null) {
            lx7Var3 = new lx7();
            em0Var3.r = lx7Var3;
        }
        byte b2 = 10;
        lx7Var3.d(this, new mgf(this, b2));
        em0 em0Var4 = this.p0;
        lx7 lx7Var4 = em0Var4.s;
        if (lx7Var4 == null) {
            lx7Var4 = new lx7();
            em0Var4.s = lx7Var4;
        }
        lx7Var4.d(this, new g4a(this, b2));
        em0 em0Var5 = this.p0;
        lx7 lx7Var5 = em0Var5.t;
        if (lx7Var5 == null) {
            lx7Var5 = new lx7();
            em0Var5.t = lx7Var5;
        }
        byte b3 = 1;
        lx7Var5.d(this, new ll0(this, b3));
        em0 em0Var6 = this.p0;
        lx7 lx7Var6 = em0Var6.v;
        if (lx7Var6 == null) {
            lx7Var6 = new lx7();
            em0Var6.v = lx7Var6;
        }
        lx7Var6.d(this, new ml0(this, b3));
    }
}
