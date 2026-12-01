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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class mj0 extends fr4 {
    public final Handler l0 = new Handler(Looper.getMainLooper());
    public xj0 m0;

    @Override // fr4
    public final void H() {
        this.V = true;
        if (Build.VERSION.SDK_INT == 29 && eyd.b(this.m0.c())) {
            xj0 xj0Var = this.m0;
            xj0Var.o = true;
            this.l0.postDelayed(new lj0(xj0Var, (byte) 2), 250L);
        }
    }

    @Override // fr4
    public final void I() {
        this.V = true;
        if (Build.VERSION.SDK_INT >= 29 || this.m0.m) {
            return;
        }
        ir4 k = k();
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
                    V(10, hqe.a(n(), 10));
                }
            }
            xj0 xj0Var = this.m0;
            ni2 ni2Var = xj0Var.g;
            if (ni2Var == null) {
                ni2Var = new ni2((byte) 14, false);
                xj0Var.g = ni2Var;
            }
            CancellationSignal cancellationSignal = (CancellationSignal) ni2Var.b;
            if (cancellationSignal != null) {
                try {
                    kb1.a(cancellationSignal);
                } catch (NullPointerException e) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                ni2Var.b = null;
            }
            z31 z31Var = (z31) ni2Var.c;
            if (z31Var != null) {
                try {
                    z31Var.g();
                } catch (NullPointerException e2) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e2);
                }
                ni2Var.c = null;
            }
        }
    }

    public final void P() {
        this.m0.k = false;
        Q();
        if (!this.m0.m && t()) {
            ud0 ud0Var = new ud0(p());
            ud0Var.h(this);
            ud0Var.e(true, true);
        }
        Context n = n();
        if (n != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT != 29 || str == null) {
                return;
            }
            for (String str2 : n.getResources().getStringArray(R.array.delay_showing_prompt_models)) {
                if (str.equals(str2)) {
                    xj0 xj0Var = this.m0;
                    xj0Var.n = true;
                    this.l0.postDelayed(new lj0(xj0Var, (byte) 1), 600L);
                    return;
                }
            }
        }
    }

    public final void Q() {
        this.m0.k = false;
        if (t()) {
            is4 p = p();
            ak4 ak4Var = (ak4) p.D("androidx.biometric.FingerprintDialogFragment");
            if (ak4Var != null) {
                if (ak4Var.t()) {
                    ak4Var.O(false);
                    return;
                }
                ud0 ud0Var = new ud0(p);
                ud0Var.h(ak4Var);
                ud0Var.e(true, true);
            }
        }
    }

    public final boolean R() {
        return Build.VERSION.SDK_INT <= 28 && eyd.b(this.m0.c());
    }

    public final boolean S() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            ir4 k = k();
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
            return n == null || n.getPackageManager() == null || !yy7.a(n.getPackageManager());
        }
        return true;
    }

    public final void T() {
        ir4 k = k();
        if (k == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a = u06.a(k);
        if (a == null) {
            U(12, q(R.string.generic_error_no_keyguard));
            return;
        }
        xj0 xj0Var = this.m0;
        tj0 tj0Var = xj0Var.d;
        String str = tj0Var != null ? tj0Var.a : null;
        xj0Var.getClass();
        tj0 tj0Var2 = this.m0.d;
        Intent a2 = gj0.a(a, str, tj0Var2 != null ? tj0Var2.b : null);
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
        xj0 xj0Var = this.m0;
        if (xj0Var.m) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
            return;
        }
        if (!xj0Var.l) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
            return;
        }
        xj0Var.l = false;
        Executor executor = xj0Var.b;
        if (executor == null) {
            executor = new kj0((byte) 1);
        }
        executor.execute(new cj0(this, i, charSequence, (byte) 0));
    }

    public final void W(rj0 rj0Var) {
        xj0 xj0Var = this.m0;
        if (xj0Var.l) {
            boolean z = false;
            xj0Var.l = false;
            Executor executor = xj0Var.b;
            if (executor == null) {
                executor = new kj0((byte) 1);
            }
            executor.execute(new vu4(this, rj0Var, z, (byte) 3));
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
        xj0 xj0Var = this.m0;
        cn7 cn7Var = xj0Var.y;
        if (cn7Var == null) {
            cn7Var = new cn7();
            xj0Var.y = cn7Var;
        }
        xj0.f(cn7Var, charSequence);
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
        xj0 xj0Var = this.m0;
        xj0Var.k = true;
        xj0Var.l = true;
        byte b = 14;
        boolean z = false;
        String str = null;
        r5 = null;
        r5 = null;
        r5 = null;
        un3 un3Var = null;
        if (!S()) {
            BiometricPrompt.Builder d = hj0.d(K().getApplicationContext());
            xj0 xj0Var2 = this.m0;
            tj0 tj0Var = xj0Var2.d;
            String str2 = tj0Var != null ? tj0Var.a : null;
            xj0Var2.getClass();
            tj0 tj0Var2 = this.m0.d;
            String str3 = tj0Var2 != null ? tj0Var2.b : null;
            if (str2 != null) {
                hj0.g(d, str2);
            }
            if (str3 != null) {
                hj0.e(d, str3);
            }
            xj0 xj0Var3 = this.m0;
            String str4 = xj0Var3.i;
            if (str4 != null) {
                str = str4;
            } else {
                tj0 tj0Var3 = xj0Var3.d;
                if (tj0Var3 != null && (str = tj0Var3.c) == null) {
                    str = "";
                }
            }
            if (!TextUtils.isEmpty(str)) {
                Executor executor = this.m0.b;
                if (executor == null) {
                    executor = new kj0((byte) 1);
                }
                xj0 xj0Var4 = this.m0;
                wj0 wj0Var = xj0Var4.h;
                if (wj0Var == null) {
                    wj0Var = new wj0(xj0Var4);
                    xj0Var4.h = wj0Var;
                }
                hj0.f(d, str, executor, wj0Var);
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29) {
                tj0 tj0Var4 = this.m0.d;
                ij0.a(d, true);
            }
            int c = this.m0.c();
            if (i2 >= 30) {
                jj0.a(d, c);
            } else if (i2 >= 29) {
                ij0.b(d, eyd.b(c));
            }
            BiometricPrompt c2 = hj0.c(d);
            Context n = n();
            BiometricPrompt.CryptoObject b2 = ule.b(this.m0.e);
            xj0 xj0Var5 = this.m0;
            ni2 ni2Var = xj0Var5.g;
            if (ni2Var == null) {
                ni2Var = new ni2(b, z);
                xj0Var5.g = ni2Var;
            }
            CancellationSignal cancellationSignal2 = (CancellationSignal) ni2Var.b;
            if (cancellationSignal2 == null) {
                cancellationSignal2 = kb1.b();
                ni2Var.b = cancellationSignal2;
            }
            kj0 kj0Var = new kj0((byte) 0);
            xj0 xj0Var6 = this.m0;
            f50 f50Var = xj0Var6.f;
            if (f50Var == null) {
                f50Var = new f50(new vj0(xj0Var6));
                xj0Var6.f = f50Var;
            }
            BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback = f50Var.a;
            if (biometricPrompt$AuthenticationCallback == null) {
                biometricPrompt$AuthenticationCallback = c50.a(f50Var.c);
                f50Var.a = biometricPrompt$AuthenticationCallback;
            }
            try {
                if (b2 == null) {
                    hj0.b(c2, cancellationSignal2, kj0Var, biometricPrompt$AuthenticationCallback);
                } else {
                    hj0.a(c2, b2, cancellationSignal2, kj0Var, biometricPrompt$AuthenticationCallback);
                }
                return;
            } catch (NullPointerException e) {
                Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", e);
                U(1, n != null ? n.getString(R.string.default_error_msg) : "");
                return;
            }
        }
        Context applicationContext = K().getApplicationContext();
        FingerprintManager c3 = ck4.c(applicationContext);
        if (c3 == null || !ck4.e(c3)) {
            i = 12;
        } else {
            FingerprintManager c4 = ck4.c(applicationContext);
            i = (c4 == null || !ck4.d(c4)) ? 11 : 0;
        }
        if (i != 0) {
            U(i, hqe.a(applicationContext, i));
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
            this.l0.postDelayed(new dj0(this, (byte) 1), 500L);
            ak4 ak4Var = new ak4();
            is4 p = p();
            ak4Var.y0 = false;
            ak4Var.z0 = true;
            ud0 ud0Var = new ud0(p);
            ud0Var.o = true;
            ud0Var.f(0, ak4Var, "androidx.biometric.FingerprintDialogFragment");
            ud0Var.e(false, true);
            xj0 xj0Var7 = this.m0;
            xj0Var7.j = (byte) 0;
            sj0 sj0Var = xj0Var7.e;
            if (sj0Var != null) {
                Cipher cipher = sj0Var.b;
                if (cipher != null) {
                    un3Var = new un3(cipher);
                } else {
                    Signature signature = sj0Var.a;
                    if (signature != null) {
                        un3Var = new un3(signature);
                    } else {
                        Mac mac = sj0Var.c;
                        if (mac != null) {
                            un3Var = new un3(mac);
                        } else if (Build.VERSION.SDK_INT >= 30 && sj0Var.d != null) {
                            Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
                        }
                    }
                }
            }
            xj0 xj0Var8 = this.m0;
            ni2 ni2Var2 = xj0Var8.g;
            if (ni2Var2 == null) {
                ni2Var2 = new ni2(b, z);
                xj0Var8.g = ni2Var2;
            }
            z31 z31Var = (z31) ni2Var2.c;
            if (z31Var == null) {
                z31Var = new z31((byte) 1);
                ni2Var2.c = z31Var;
            }
            xj0 xj0Var9 = this.m0;
            f50 f50Var2 = xj0Var9.f;
            if (f50Var2 == null) {
                f50Var2 = new f50(new vj0(xj0Var9));
                xj0Var9.f = f50Var2;
            }
            sed sedVar = f50Var2.b;
            if (sedVar == null) {
                sedVar = new sed(f50Var2);
                f50Var2.b = sedVar;
            }
            try {
                synchronized (z31Var) {
                    if (((CancellationSignal) z31Var.c) == null) {
                        CancellationSignal cancellationSignal3 = new CancellationSignal();
                        z31Var.c = cancellationSignal3;
                        if (z31Var.b) {
                            cancellationSignal3.cancel();
                        }
                    }
                    cancellationSignal = (CancellationSignal) z31Var.c;
                }
                FingerprintManager c5 = ck4.c(applicationContext);
                if (c5 != null) {
                    ck4.a(c5, ck4.g(un3Var), cancellationSignal, new bk4(sedVar));
                }
            } catch (NullPointerException e2) {
                Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e2);
                U(1, hqe.a(applicationContext, 1));
            }
        }
    }

    @Override // fr4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        if (i == 1) {
            this.m0.m = false;
            if (i2 == -1) {
                W(new rj0(null, 1));
            } else {
                U(10, q(R.string.generic_error_user_canceled));
            }
        }
    }

    @Override // fr4
    public final void z(Bundle bundle) {
        super.z(bundle);
        if (k() == null) {
            return;
        }
        xj0 xj0Var = (xj0) new xm8(k()).r(xj0.class);
        this.m0 = xj0Var;
        cn7 cn7Var = xj0Var.p;
        if (cn7Var == null) {
            cn7Var = new cn7();
            xj0Var.p = cn7Var;
        }
        byte b = 0;
        cn7Var.d(this, new ej0(this, b));
        xj0 xj0Var2 = this.m0;
        cn7 cn7Var2 = xj0Var2.q;
        if (cn7Var2 == null) {
            cn7Var2 = new cn7();
            xj0Var2.q = cn7Var2;
        }
        cn7Var2.d(this, new fj0(this, b));
        xj0 xj0Var3 = this.m0;
        cn7 cn7Var3 = xj0Var3.r;
        if (cn7Var3 == null) {
            cn7Var3 = new cn7();
            xj0Var3.r = cn7Var3;
        }
        cn7Var3.d(this, new xl6(this, (byte) 9));
        xj0 xj0Var4 = this.m0;
        cn7 cn7Var4 = xj0Var4.s;
        if (cn7Var4 == null) {
            cn7Var4 = new cn7();
            xj0Var4.s = cn7Var4;
        }
        cn7Var4.d(this, new sed(this));
        xj0 xj0Var5 = this.m0;
        cn7 cn7Var5 = xj0Var5.t;
        if (cn7Var5 == null) {
            cn7Var5 = new cn7();
            xj0Var5.t = cn7Var5;
        }
        byte b2 = 1;
        cn7Var5.d(this, new ej0(this, b2));
        xj0 xj0Var6 = this.m0;
        cn7 cn7Var6 = xj0Var6.v;
        if (cn7Var6 == null) {
            cn7Var6 = new cn7();
            xj0Var6.v = cn7Var6;
        }
        cn7Var6.d(this, new fj0(this, b2));
    }
}
