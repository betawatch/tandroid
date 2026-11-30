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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class bj0 extends jq4 {
    public final Handler l0 = new Handler(Looper.getMainLooper());
    public mj0 m0;

    @Override // jq4
    public final void H() {
        this.V = true;
        if (Build.VERSION.SDK_INT == 29 && axd.b(this.m0.c())) {
            mj0 mj0Var = this.m0;
            mj0Var.o = true;
            this.l0.postDelayed(new aj0(mj0Var, (byte) 2), 250L);
        }
    }

    @Override // jq4
    public final void I() {
        this.V = true;
        if (Build.VERSION.SDK_INT >= 29 || this.m0.m) {
            return;
        }
        mq4 k = k();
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
                    V(10, ape.a(n(), 10));
                }
            }
            mj0 mj0Var = this.m0;
            uh2 uh2Var = mj0Var.g;
            if (uh2Var == null) {
                uh2Var = new uh2((byte) 14);
                mj0Var.g = uh2Var;
            }
            CancellationSignal cancellationSignal = (CancellationSignal) uh2Var.b;
            if (cancellationSignal != null) {
                try {
                    ya1.a(cancellationSignal);
                } catch (NullPointerException e) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                uh2Var.b = null;
            }
            o31 o31Var = (o31) uh2Var.c;
            if (o31Var != null) {
                try {
                    o31Var.h();
                } catch (NullPointerException e2) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e2);
                }
                uh2Var.c = null;
            }
        }
    }

    public final void P() {
        this.m0.k = false;
        Q();
        if (!this.m0.m && t()) {
            kd0 kd0Var = new kd0(p());
            kd0Var.h(this);
            kd0Var.e(true, true);
        }
        Context n = n();
        if (n != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT != 29 || str == null) {
                return;
            }
            for (String str2 : n.getResources().getStringArray(R.array.delay_showing_prompt_models)) {
                if (str.equals(str2)) {
                    mj0 mj0Var = this.m0;
                    mj0Var.n = true;
                    this.l0.postDelayed(new aj0(mj0Var, (byte) 1), 600L);
                    return;
                }
            }
        }
    }

    public final void Q() {
        this.m0.k = false;
        if (t()) {
            mr4 p = p();
            ej4 ej4Var = (ej4) p.D("androidx.biometric.FingerprintDialogFragment");
            if (ej4Var != null) {
                if (ej4Var.t()) {
                    ej4Var.O(false);
                    return;
                }
                kd0 kd0Var = new kd0(p);
                kd0Var.h(ej4Var);
                kd0Var.e(true, true);
            }
        }
    }

    public final boolean R() {
        return Build.VERSION.SDK_INT <= 28 && axd.b(this.m0.c());
    }

    public final boolean S() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            mq4 k = k();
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
            return n == null || n.getPackageManager() == null || !tx7.a(n.getPackageManager());
        }
        return true;
    }

    public final void T() {
        mq4 k = k();
        if (k == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a = xz5.a(k);
        if (a == null) {
            U(12, q(R.string.generic_error_no_keyguard));
            return;
        }
        mj0 mj0Var = this.m0;
        ij0 ij0Var = mj0Var.d;
        String str = ij0Var != null ? ij0Var.a : null;
        mj0Var.getClass();
        ij0 ij0Var2 = this.m0.d;
        Intent a2 = vi0.a(a, str, ij0Var2 != null ? ij0Var2.b : null);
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
        mj0 mj0Var = this.m0;
        if (mj0Var.m) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
            return;
        }
        if (!mj0Var.l) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
            return;
        }
        mj0Var.l = false;
        Executor executor = mj0Var.b;
        if (executor == null) {
            executor = new zi0((byte) 1);
        }
        executor.execute(new ri0(this, i, charSequence, (byte) 0));
    }

    public final void W(gj0 gj0Var) {
        mj0 mj0Var = this.m0;
        if (mj0Var.l) {
            boolean z = false;
            mj0Var.l = false;
            Executor executor = mj0Var.b;
            if (executor == null) {
                executor = new zi0((byte) 1);
            }
            executor.execute(new zt4(this, gj0Var, z, (byte) 3));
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
        mj0 mj0Var = this.m0;
        cm7 cm7Var = mj0Var.y;
        if (cm7Var == null) {
            cm7Var = new cm7();
            mj0Var.y = cm7Var;
        }
        mj0.f(cm7Var, charSequence);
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
        mj0 mj0Var = this.m0;
        mj0Var.k = true;
        mj0Var.l = true;
        String str = null;
        r5 = null;
        r5 = null;
        r5 = null;
        cn3 cn3Var = null;
        if (!S()) {
            BiometricPrompt.Builder d = wi0.d(K().getApplicationContext());
            mj0 mj0Var2 = this.m0;
            ij0 ij0Var = mj0Var2.d;
            String str2 = ij0Var != null ? ij0Var.a : null;
            mj0Var2.getClass();
            ij0 ij0Var2 = this.m0.d;
            String str3 = ij0Var2 != null ? ij0Var2.b : null;
            if (str2 != null) {
                wi0.g(d, str2);
            }
            if (str3 != null) {
                wi0.e(d, str3);
            }
            mj0 mj0Var3 = this.m0;
            String str4 = mj0Var3.i;
            if (str4 != null) {
                str = str4;
            } else {
                ij0 ij0Var3 = mj0Var3.d;
                if (ij0Var3 != null && (str = ij0Var3.c) == null) {
                    str = "";
                }
            }
            if (!TextUtils.isEmpty(str)) {
                Executor executor = this.m0.b;
                if (executor == null) {
                    executor = new zi0((byte) 1);
                }
                mj0 mj0Var4 = this.m0;
                lj0 lj0Var = mj0Var4.h;
                if (lj0Var == null) {
                    lj0Var = new lj0(mj0Var4);
                    mj0Var4.h = lj0Var;
                }
                wi0.f(d, str, executor, lj0Var);
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29) {
                ij0 ij0Var4 = this.m0.d;
                xi0.a(d, true);
            }
            int c = this.m0.c();
            if (i2 >= 30) {
                yi0.a(d, c);
            } else if (i2 >= 29) {
                xi0.b(d, axd.b(c));
            }
            BiometricPrompt c2 = wi0.c(d);
            Context n = n();
            BiometricPrompt.CryptoObject b = nke.b(this.m0.e);
            mj0 mj0Var5 = this.m0;
            uh2 uh2Var = mj0Var5.g;
            if (uh2Var == null) {
                uh2Var = new uh2((byte) 14);
                mj0Var5.g = uh2Var;
            }
            CancellationSignal cancellationSignal2 = (CancellationSignal) uh2Var.b;
            if (cancellationSignal2 == null) {
                cancellationSignal2 = ya1.b();
                uh2Var.b = cancellationSignal2;
            }
            zi0 zi0Var = new zi0((byte) 0);
            mj0 mj0Var6 = this.m0;
            v40 v40Var = mj0Var6.f;
            if (v40Var == null) {
                v40Var = new v40(new kj0(mj0Var6));
                mj0Var6.f = v40Var;
            }
            BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback = v40Var.a;
            if (biometricPrompt$AuthenticationCallback == null) {
                biometricPrompt$AuthenticationCallback = s40.a(v40Var.c);
                v40Var.a = biometricPrompt$AuthenticationCallback;
            }
            try {
                if (b == null) {
                    wi0.b(c2, cancellationSignal2, zi0Var, biometricPrompt$AuthenticationCallback);
                } else {
                    wi0.a(c2, b, cancellationSignal2, zi0Var, biometricPrompt$AuthenticationCallback);
                }
                return;
            } catch (NullPointerException e) {
                Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", e);
                U(1, n != null ? n.getString(R.string.default_error_msg) : "");
                return;
            }
        }
        Context applicationContext = K().getApplicationContext();
        FingerprintManager c3 = gj4.c(applicationContext);
        if (c3 == null || !gj4.e(c3)) {
            i = 12;
        } else {
            FingerprintManager c4 = gj4.c(applicationContext);
            i = (c4 == null || !gj4.d(c4)) ? 11 : 0;
        }
        if (i != 0) {
            U(i, ape.a(applicationContext, i));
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
            this.l0.postDelayed(new si0(this, (byte) 1), 500L);
            ej4 ej4Var = new ej4();
            mr4 p = p();
            ej4Var.y0 = false;
            ej4Var.z0 = true;
            kd0 kd0Var = new kd0(p);
            kd0Var.o = true;
            kd0Var.f(0, ej4Var, "androidx.biometric.FingerprintDialogFragment");
            kd0Var.e(false, true);
            mj0 mj0Var7 = this.m0;
            mj0Var7.j = (byte) 0;
            hj0 hj0Var = mj0Var7.e;
            if (hj0Var != null) {
                Cipher cipher = hj0Var.b;
                if (cipher != null) {
                    cn3Var = new cn3(cipher);
                } else {
                    Signature signature = hj0Var.a;
                    if (signature != null) {
                        cn3Var = new cn3(signature);
                    } else {
                        Mac mac = hj0Var.c;
                        if (mac != null) {
                            cn3Var = new cn3(mac);
                        } else if (Build.VERSION.SDK_INT >= 30 && hj0Var.d != null) {
                            Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
                        }
                    }
                }
            }
            mj0 mj0Var8 = this.m0;
            uh2 uh2Var2 = mj0Var8.g;
            if (uh2Var2 == null) {
                uh2Var2 = new uh2((byte) 14);
                mj0Var8.g = uh2Var2;
            }
            o31 o31Var = (o31) uh2Var2.c;
            if (o31Var == null) {
                o31Var = new o31((byte) 1);
                uh2Var2.c = o31Var;
            }
            mj0 mj0Var9 = this.m0;
            v40 v40Var2 = mj0Var9.f;
            if (v40Var2 == null) {
                v40Var2 = new v40(new kj0(mj0Var9));
                mj0Var9.f = v40Var2;
            }
            pdd pddVar = v40Var2.b;
            if (pddVar == null) {
                pddVar = new pdd((Object) v40Var2, (byte) 8);
                v40Var2.b = pddVar;
            }
            try {
                synchronized (o31Var) {
                    if (((CancellationSignal) o31Var.c) == null) {
                        CancellationSignal cancellationSignal3 = new CancellationSignal();
                        o31Var.c = cancellationSignal3;
                        if (o31Var.b) {
                            cancellationSignal3.cancel();
                        }
                    }
                    cancellationSignal = (CancellationSignal) o31Var.c;
                }
                FingerprintManager c5 = gj4.c(applicationContext);
                if (c5 != null) {
                    gj4.a(c5, gj4.g(cn3Var), cancellationSignal, new fj4(pddVar));
                }
            } catch (NullPointerException e2) {
                Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e2);
                U(1, ape.a(applicationContext, 1));
            }
        }
    }

    @Override // jq4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        if (i == 1) {
            this.m0.m = false;
            if (i2 == -1) {
                W(new gj0(null, 1));
            } else {
                U(10, q(R.string.generic_error_user_canceled));
            }
        }
    }

    @Override // jq4
    public final void z(Bundle bundle) {
        super.z(bundle);
        if (k() == null) {
            return;
        }
        mj0 mj0Var = (mj0) new du8(k()).j(mj0.class);
        this.m0 = mj0Var;
        cm7 cm7Var = mj0Var.p;
        if (cm7Var == null) {
            cm7Var = new cm7();
            mj0Var.p = cm7Var;
        }
        byte b = 0;
        cm7Var.d(this, new ti0(this, b));
        mj0 mj0Var2 = this.m0;
        cm7 cm7Var2 = mj0Var2.q;
        if (cm7Var2 == null) {
            cm7Var2 = new cm7();
            mj0Var2.q = cm7Var2;
        }
        cm7Var2.d(this, new ui0(this, b));
        mj0 mj0Var3 = this.m0;
        cm7 cm7Var3 = mj0Var3.r;
        if (cm7Var3 == null) {
            cm7Var3 = new cm7();
            mj0Var3.r = cm7Var3;
        }
        cm7Var3.d(this, new al6(this, (byte) 8));
        mj0 mj0Var4 = this.m0;
        cm7 cm7Var4 = mj0Var4.s;
        if (cm7Var4 == null) {
            cm7Var4 = new cm7();
            mj0Var4.s = cm7Var4;
        }
        cm7Var4.d(this, new pdd((Object) this, (byte) 10));
        mj0 mj0Var5 = this.m0;
        cm7 cm7Var5 = mj0Var5.t;
        if (cm7Var5 == null) {
            cm7Var5 = new cm7();
            mj0Var5.t = cm7Var5;
        }
        byte b2 = 1;
        cm7Var5.d(this, new ti0(this, b2));
        mj0 mj0Var6 = this.m0;
        cm7 cm7Var6 = mj0Var6.v;
        if (cm7Var6 == null) {
            cm7Var6 = new cm7();
            mj0Var6.v = cm7Var6;
        }
        cm7Var6.d(this, new ui0(this, b2));
    }
}
