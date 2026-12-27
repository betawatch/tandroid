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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class tl0 extends xx4 {
    public final Handler o0 = new Handler(Looper.getMainLooper());
    public em0 p0;

    @Override // xx4
    public final void H() {
        this.Y = true;
        if (Build.VERSION.SDK_INT == 29 && nyf.b(this.p0.c())) {
            em0 em0Var = this.p0;
            em0Var.o = true;
            this.o0.postDelayed(new sl0(em0Var, (byte) 2), 250L);
        }
    }

    @Override // xx4
    public final void I() {
        this.Y = true;
        if (Build.VERSION.SDK_INT >= 29 || this.p0.m) {
            return;
        }
        ay4 k = k();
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
                    V(10, brg.a(n(), 10));
                }
            }
            em0 em0Var = this.p0;
            rl2 rl2Var = em0Var.g;
            if (rl2Var == null) {
                rl2Var = new rl2((byte) 13, false);
                em0Var.g = rl2Var;
            }
            CancellationSignal cancellationSignal = (CancellationSignal) rl2Var.b;
            if (cancellationSignal != null) {
                try {
                    td1.a(cancellationSignal);
                } catch (NullPointerException e) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                rl2Var.b = null;
            }
            g61 g61Var = (g61) rl2Var.c;
            if (g61Var != null) {
                try {
                    g61Var.g();
                } catch (NullPointerException e2) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e2);
                }
                rl2Var.c = null;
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
            az4 p = p();
            oq4 oq4Var = (oq4) p.D("androidx.biometric.FingerprintDialogFragment");
            if (oq4Var != null) {
                if (oq4Var.t()) {
                    oq4Var.O(false);
                    return;
                }
                cg0 cg0Var = new cg0(p);
                cg0Var.h(oq4Var);
                cg0Var.e(true, true);
            }
        }
    }

    public final boolean R() {
        return Build.VERSION.SDK_INT <= 28 && nyf.b(this.p0.c());
    }

    public final boolean S() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            ay4 k = k();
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
            return n == null || n.getPackageManager() == null || !ea8.a(n.getPackageManager());
        }
        return true;
    }

    public final void T() {
        ay4 k = k();
        if (k == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a = ka6.a(k);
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
            executor.execute(new y15((Object) this, (Object) yl0Var, z, (byte) 3));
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
        xw7 xw7Var = em0Var.y;
        if (xw7Var == null) {
            xw7Var = new xw7();
            em0Var.y = xw7Var;
        }
        em0.f(xw7Var, charSequence);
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
        s63 s63Var = null;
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
                pl0.b(d, nyf.b(c));
            }
            BiometricPrompt c2 = ol0.c(d);
            Context n = n();
            BiometricPrompt.CryptoObject b3 = ong.b(this.p0.e);
            em0 em0Var5 = this.p0;
            rl2 rl2Var = em0Var5.g;
            if (rl2Var == null) {
                rl2Var = new rl2(b2, z);
                em0Var5.g = rl2Var;
            }
            CancellationSignal cancellationSignal2 = (CancellationSignal) rl2Var.b;
            if (cancellationSignal2 == null) {
                cancellationSignal2 = td1.b();
                rl2Var.b = cancellationSignal2;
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
        FingerprintManager c3 = qq4.c(applicationContext);
        if (c3 == null || !qq4.e(c3)) {
            i = 12;
        } else {
            FingerprintManager c4 = qq4.c(applicationContext);
            i = (c4 == null || !qq4.d(c4)) ? 11 : 0;
        }
        if (i != 0) {
            U(i, brg.a(applicationContext, i));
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
            oq4 oq4Var = new oq4();
            az4 p = p();
            oq4Var.B0 = false;
            oq4Var.C0 = true;
            cg0 cg0Var = new cg0(p);
            cg0Var.o = true;
            cg0Var.f(0, oq4Var, "androidx.biometric.FingerprintDialogFragment");
            cg0Var.e(false, true);
            em0 em0Var7 = this.p0;
            em0Var7.j = (byte) 0;
            zl0 zl0Var = em0Var7.e;
            if (zl0Var != null) {
                Cipher cipher = zl0Var.b;
                if (cipher != null) {
                    s63Var = new s63(cipher);
                } else {
                    Signature signature = zl0Var.a;
                    if (signature != null) {
                        s63Var = new s63(signature);
                    } else {
                        Mac mac = zl0Var.c;
                        if (mac != null) {
                            s63Var = new s63(mac);
                        } else if (Build.VERSION.SDK_INT >= 30 && zl0Var.d != null) {
                            Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
                        }
                    }
                }
            }
            em0 em0Var8 = this.p0;
            rl2 rl2Var2 = em0Var8.g;
            if (rl2Var2 == null) {
                rl2Var2 = new rl2(b2, z);
                em0Var8.g = rl2Var2;
            }
            g61 g61Var = (g61) rl2Var2.c;
            if (g61Var == null) {
                g61Var = new g61(b);
                rl2Var2.c = g61Var;
            }
            em0 em0Var9 = this.p0;
            n70 n70Var2 = em0Var9.f;
            if (n70Var2 == null) {
                n70Var2 = new n70(new cm0(em0Var9));
                em0Var9.f = n70Var2;
            }
            xef xefVar = n70Var2.b;
            if (xefVar == null) {
                xefVar = new xef((Object) n70Var2, (byte) 8);
                n70Var2.b = xefVar;
            }
            try {
                synchronized (g61Var) {
                    if (((CancellationSignal) g61Var.c) == null) {
                        CancellationSignal cancellationSignal3 = new CancellationSignal();
                        g61Var.c = cancellationSignal3;
                        if (g61Var.b) {
                            cancellationSignal3.cancel();
                        }
                    }
                    cancellationSignal = (CancellationSignal) g61Var.c;
                }
                FingerprintManager c5 = qq4.c(applicationContext);
                if (c5 != null) {
                    qq4.a(c5, qq4.g(s63Var), cancellationSignal, new pq4(xefVar));
                }
            } catch (NullPointerException e2) {
                Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e2);
                U(1, brg.a(applicationContext, 1));
            }
        }
    }

    @Override // xx4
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

    @Override // xx4
    public final void z(Bundle bundle) {
        super.z(bundle);
        if (k() == null) {
            return;
        }
        em0 em0Var = (em0) new qr8(k()).U0(em0.class);
        this.p0 = em0Var;
        xw7 xw7Var = em0Var.p;
        if (xw7Var == null) {
            xw7Var = new xw7();
            em0Var.p = xw7Var;
        }
        byte b = 0;
        xw7Var.d(this, new ll0(this, b));
        em0 em0Var2 = this.p0;
        xw7 xw7Var2 = em0Var2.q;
        if (xw7Var2 == null) {
            xw7Var2 = new xw7();
            em0Var2.q = xw7Var2;
        }
        xw7Var2.d(this, new ml0(this, b));
        em0 em0Var3 = this.p0;
        xw7 xw7Var3 = em0Var3.r;
        if (xw7Var3 == null) {
            xw7Var3 = new xw7();
            em0Var3.r = xw7Var3;
        }
        byte b2 = 10;
        xw7Var3.d(this, new xef(this, b2));
        em0 em0Var4 = this.p0;
        xw7 xw7Var4 = em0Var4.s;
        if (xw7Var4 == null) {
            xw7Var4 = new xw7();
            em0Var4.s = xw7Var4;
        }
        xw7Var4.d(this, new h3a(this, b2));
        em0 em0Var5 = this.p0;
        xw7 xw7Var5 = em0Var5.t;
        if (xw7Var5 == null) {
            xw7Var5 = new xw7();
            em0Var5.t = xw7Var5;
        }
        byte b3 = 1;
        xw7Var5.d(this, new ll0(this, b3));
        em0 em0Var6 = this.p0;
        xw7 xw7Var6 = em0Var6.v;
        if (xw7Var6 == null) {
            xw7Var6 = new xw7();
            em0Var6.v = xw7Var6;
        }
        xw7Var6.d(this, new ml0(this, b3));
    }
}
