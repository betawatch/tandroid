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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class kk0 extends et4 {
    public final Handler l0 = new Handler(Looper.getMainLooper());
    public vk0 m0;

    @Override // et4
    public final void H() {
        this.V = true;
        if (Build.VERSION.SDK_INT == 29 && c6e.b(this.m0.c())) {
            vk0 vk0Var = this.m0;
            vk0Var.o = true;
            this.l0.postDelayed(new jk0(vk0Var, (byte) 2), 250L);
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
                    V(10, wye.a(n(), 10));
                }
            }
            vk0 vk0Var = this.m0;
            a57 a57Var = vk0Var.g;
            if (a57Var == null) {
                a57Var = new a57((byte) 12, false);
                vk0Var.g = a57Var;
            }
            CancellationSignal cancellationSignal = (CancellationSignal) a57Var.b;
            if (cancellationSignal != null) {
                try {
                    hc1.a(cancellationSignal);
                } catch (NullPointerException e) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                a57Var.b = null;
            }
            t41 t41Var = (t41) a57Var.c;
            if (t41Var != null) {
                try {
                    t41Var.g();
                } catch (NullPointerException e2) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e2);
                }
                a57Var.c = null;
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
            hu4 p = p();
            vl4 vl4Var = (vl4) p.D("androidx.biometric.FingerprintDialogFragment");
            if (vl4Var != null) {
                if (vl4Var.t()) {
                    vl4Var.O(false);
                    return;
                }
                te0 te0Var = new te0(p);
                te0Var.h(vl4Var);
                te0Var.e(true, true);
            }
        }
    }

    public final boolean R() {
        return Build.VERSION.SDK_INT <= 28 && c6e.b(this.m0.c());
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
            return n == null || n.getPackageManager() == null || !u48.a(n.getPackageManager());
        }
        return true;
    }

    public final void T() {
        ht4 k = k();
        if (k == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a = t46.a(k);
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
            executor.execute(new dx4(this, pk0Var, z, (byte) 3));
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
        hr7 hr7Var = vk0Var.y;
        if (hr7Var == null) {
            hr7Var = new hr7();
            vk0Var.y = hr7Var;
        }
        vk0.f(hr7Var, charSequence);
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
        byte b = 12;
        boolean z = false;
        String str = null;
        r5 = null;
        r5 = null;
        r5 = null;
        ue3 ue3Var = null;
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
                gk0.b(d, c6e.b(c));
            }
            BiometricPrompt c2 = fk0.c(d);
            Context n = n();
            BiometricPrompt.CryptoObject b2 = jue.b(this.m0.e);
            vk0 vk0Var5 = this.m0;
            a57 a57Var = vk0Var5.g;
            if (a57Var == null) {
                a57Var = new a57(b, z);
                vk0Var5.g = a57Var;
            }
            CancellationSignal cancellationSignal2 = (CancellationSignal) a57Var.b;
            if (cancellationSignal2 == null) {
                cancellationSignal2 = hc1.b();
                a57Var.b = cancellationSignal2;
            }
            ik0 ik0Var = new ik0((byte) 0);
            vk0 vk0Var6 = this.m0;
            e60 e60Var = vk0Var6.f;
            if (e60Var == null) {
                e60Var = new e60(new tk0(vk0Var6));
                vk0Var6.f = e60Var;
            }
            BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback = e60Var.a;
            if (biometricPrompt$AuthenticationCallback == null) {
                biometricPrompt$AuthenticationCallback = b60.a(e60Var.c);
                e60Var.a = biometricPrompt$AuthenticationCallback;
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
        FingerprintManager c3 = xl4.c(applicationContext);
        if (c3 == null || !xl4.e(c3)) {
            i = 12;
        } else {
            FingerprintManager c4 = xl4.c(applicationContext);
            i = (c4 == null || !xl4.d(c4)) ? 11 : 0;
        }
        if (i != 0) {
            U(i, wye.a(applicationContext, i));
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
            vl4 vl4Var = new vl4();
            hu4 p = p();
            vl4Var.y0 = false;
            vl4Var.z0 = true;
            te0 te0Var = new te0(p);
            te0Var.o = true;
            te0Var.f(0, vl4Var, "androidx.biometric.FingerprintDialogFragment");
            te0Var.e(false, true);
            vk0 vk0Var7 = this.m0;
            vk0Var7.j = (byte) 0;
            qk0 qk0Var = vk0Var7.e;
            if (qk0Var != null) {
                Cipher cipher = qk0Var.b;
                if (cipher != null) {
                    ue3Var = new ue3(cipher);
                } else {
                    Signature signature = qk0Var.a;
                    if (signature != null) {
                        ue3Var = new ue3(signature);
                    } else {
                        Mac mac = qk0Var.c;
                        if (mac != null) {
                            ue3Var = new ue3(mac);
                        } else if (Build.VERSION.SDK_INT >= 30 && qk0Var.d != null) {
                            Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
                        }
                    }
                }
            }
            vk0 vk0Var8 = this.m0;
            a57 a57Var2 = vk0Var8.g;
            if (a57Var2 == null) {
                a57Var2 = new a57(b, z);
                vk0Var8.g = a57Var2;
            }
            t41 t41Var = (t41) a57Var2.c;
            if (t41Var == null) {
                t41Var = new t41((byte) 1);
                a57Var2.c = t41Var;
            }
            vk0 vk0Var9 = this.m0;
            e60 e60Var2 = vk0Var9.f;
            if (e60Var2 == null) {
                e60Var2 = new e60(new tk0(vk0Var9));
                vk0Var9.f = e60Var2;
            }
            mnd mndVar = e60Var2.b;
            if (mndVar == null) {
                mndVar = new mnd((Object) e60Var2, (byte) 8);
                e60Var2.b = mndVar;
            }
            try {
                synchronized (t41Var) {
                    if (((CancellationSignal) t41Var.c) == null) {
                        CancellationSignal cancellationSignal3 = new CancellationSignal();
                        t41Var.c = cancellationSignal3;
                        if (t41Var.b) {
                            cancellationSignal3.cancel();
                        }
                    }
                    cancellationSignal = (CancellationSignal) t41Var.c;
                }
                FingerprintManager c5 = xl4.c(applicationContext);
                if (c5 != null) {
                    xl4.a(c5, xl4.g(ue3Var), cancellationSignal, new wl4(mndVar));
                }
            } catch (NullPointerException e2) {
                Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e2);
                U(1, wye.a(applicationContext, 1));
            }
        }
    }

    @Override // et4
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

    @Override // et4
    public final void z(Bundle bundle) {
        super.z(bundle);
        if (k() == null) {
            return;
        }
        vk0 vk0Var = (vk0) new wh8(k()).p0(vk0.class);
        this.m0 = vk0Var;
        hr7 hr7Var = vk0Var.p;
        if (hr7Var == null) {
            hr7Var = new hr7();
            vk0Var.p = hr7Var;
        }
        byte b = 0;
        hr7Var.d(this, new ck0(this, b));
        vk0 vk0Var2 = this.m0;
        hr7 hr7Var2 = vk0Var2.q;
        if (hr7Var2 == null) {
            hr7Var2 = new hr7();
            vk0Var2.q = hr7Var2;
        }
        hr7Var2.d(this, new dk0(this, b));
        vk0 vk0Var3 = this.m0;
        hr7 hr7Var3 = vk0Var3.r;
        if (hr7Var3 == null) {
            hr7Var3 = new hr7();
            vk0Var3.r = hr7Var3;
        }
        hr7Var3.d(this, new mnd((Object) this, (byte) 10));
        vk0 vk0Var4 = this.m0;
        hr7 hr7Var4 = vk0Var4.s;
        if (hr7Var4 == null) {
            hr7Var4 = new hr7();
            vk0Var4.s = hr7Var4;
        }
        hr7Var4.d(this, new vx9((Object) this, (byte) 11));
        vk0 vk0Var5 = this.m0;
        hr7 hr7Var5 = vk0Var5.t;
        if (hr7Var5 == null) {
            hr7Var5 = new hr7();
            vk0Var5.t = hr7Var5;
        }
        byte b2 = 1;
        hr7Var5.d(this, new ck0(this, b2));
        vk0 vk0Var6 = this.m0;
        hr7 hr7Var6 = vk0Var6.v;
        if (hr7Var6 == null) {
            hr7Var6 = new hr7();
            vk0Var6.v = hr7Var6;
        }
        hr7Var6.d(this, new dk0(this, b2));
    }
}
