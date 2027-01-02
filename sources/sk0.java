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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class sk0 extends sp4 {
    public final Handler o0 = new Handler(Looper.getMainLooper());
    public cl0 p0;

    @Override // sp4
    public final void H() {
        this.Y = true;
        if (Build.VERSION.SDK_INT == 29 && t1h.b(this.p0.c())) {
            cl0 cl0Var = this.p0;
            cl0Var.o = true;
            this.o0.postDelayed(new rk0(cl0Var, (byte) 2), 250L);
        }
    }

    @Override // sp4
    public final void I() {
        this.Y = true;
        if (Build.VERSION.SDK_INT >= 29 || this.p0.m) {
            return;
        }
        vp4 k = k();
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
                    V(10, dwh.a(n(), 10));
                }
            }
            cl0 cl0Var = this.p0;
            yg2 yg2Var = cl0Var.g;
            if (yg2Var == null) {
                yg2Var = new yg2((byte) 13, false);
                cl0Var.g = yg2Var;
            }
            CancellationSignal cancellationSignal = (CancellationSignal) yg2Var.b;
            if (cancellationSignal != null) {
                try {
                    sb1.a(cancellationSignal);
                } catch (NullPointerException e) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                yg2Var.b = null;
            }
            n41 n41Var = (n41) yg2Var.c;
            if (n41Var != null) {
                try {
                    n41Var.q();
                } catch (NullPointerException e2) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e2);
                }
                yg2Var.c = null;
            }
        }
    }

    public final void P() {
        this.p0.k = false;
        Q();
        if (!this.p0.m && t()) {
            cf0 cf0Var = new cf0(p());
            cf0Var.h(this);
            cf0Var.e(true, true);
        }
        Context n = n();
        if (n != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT != 29 || str == null) {
                return;
            }
            for (String str2 : n.getResources().getStringArray(R.array.delay_showing_prompt_models)) {
                if (str.equals(str2)) {
                    cl0 cl0Var = this.p0;
                    cl0Var.n = true;
                    this.o0.postDelayed(new rk0(cl0Var, (byte) 1), 600L);
                    return;
                }
            }
        }
    }

    public final void Q() {
        this.p0.k = false;
        if (t()) {
            uq4 p = p();
            pi4 pi4Var = (pi4) p.D("androidx.biometric.FingerprintDialogFragment");
            if (pi4Var != null) {
                if (pi4Var.t()) {
                    pi4Var.O(false);
                    return;
                }
                cf0 cf0Var = new cf0(p);
                cf0Var.h(pi4Var);
                cf0Var.e(true, true);
            }
        }
    }

    public final boolean R() {
        return Build.VERSION.SDK_INT <= 28 && t1h.b(this.p0.c());
    }

    public final boolean S() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            vp4 k = k();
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
            return n == null || n.getPackageManager() == null || !ey7.a(n.getPackageManager());
        }
        return true;
    }

    public final void T() {
        vp4 k = k();
        if (k == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a = dz5.a(k);
        if (a == null) {
            U(12, q(R.string.generic_error_no_keyguard));
            return;
        }
        cl0 cl0Var = this.p0;
        yk0 yk0Var = cl0Var.d;
        String str = yk0Var != null ? yk0Var.a : null;
        cl0Var.getClass();
        yk0 yk0Var2 = this.p0.d;
        Intent a2 = mk0.a(a, str, yk0Var2 != null ? yk0Var2.b : null);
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
        cl0 cl0Var = this.p0;
        if (cl0Var.m) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
            return;
        }
        if (!cl0Var.l) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
            return;
        }
        cl0Var.l = false;
        Executor executor = cl0Var.b;
        if (executor == null) {
            executor = new qk0((byte) 1);
        }
        executor.execute(new ik0(this, i, charSequence, (byte) 0));
    }

    public final void W(wk0 wk0Var) {
        cl0 cl0Var = this.p0;
        if (cl0Var.l) {
            boolean z = false;
            cl0Var.l = false;
            Executor executor = cl0Var.b;
            if (executor == null) {
                executor = new qk0((byte) 1);
            }
            executor.execute(new qt4((Object) this, (Object) wk0Var, z, (byte) 3));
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
        cl0 cl0Var = this.p0;
        sk7 sk7Var = cl0Var.y;
        if (sk7Var == null) {
            sk7Var = new sk7();
            cl0Var.y = sk7Var;
        }
        cl0.f(sk7Var, charSequence);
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
        cl0 cl0Var = this.p0;
        byte b = 1;
        cl0Var.k = true;
        cl0Var.l = true;
        byte b2 = 13;
        boolean z = false;
        String str = null;
        r5 = null;
        r5 = null;
        r5 = null;
        qg2 qg2Var = null;
        if (!S()) {
            BiometricPrompt.Builder d = nk0.d(K().getApplicationContext());
            cl0 cl0Var2 = this.p0;
            yk0 yk0Var = cl0Var2.d;
            String str2 = yk0Var != null ? yk0Var.a : null;
            cl0Var2.getClass();
            yk0 yk0Var2 = this.p0.d;
            String str3 = yk0Var2 != null ? yk0Var2.b : null;
            if (str2 != null) {
                nk0.g(d, str2);
            }
            if (str3 != null) {
                nk0.e(d, str3);
            }
            cl0 cl0Var3 = this.p0;
            String str4 = cl0Var3.i;
            if (str4 != null) {
                str = str4;
            } else {
                yk0 yk0Var3 = cl0Var3.d;
                if (yk0Var3 != null && (str = yk0Var3.c) == null) {
                    str = "";
                }
            }
            if (!TextUtils.isEmpty(str)) {
                Executor executor = this.p0.b;
                if (executor == null) {
                    executor = new qk0((byte) 1);
                }
                cl0 cl0Var4 = this.p0;
                bl0 bl0Var = cl0Var4.h;
                if (bl0Var == null) {
                    bl0Var = new bl0(cl0Var4);
                    cl0Var4.h = bl0Var;
                }
                nk0.f(d, str, executor, bl0Var);
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29) {
                yk0 yk0Var4 = this.p0.d;
                ok0.a(d, true);
            }
            int c = this.p0.c();
            if (i2 >= 30) {
                pk0.a(d, c);
            } else if (i2 >= 29) {
                ok0.b(d, t1h.b(c));
            }
            BiometricPrompt c2 = nk0.c(d);
            Context n = n();
            BiometricPrompt.CryptoObject b3 = srh.b(this.p0.e);
            cl0 cl0Var5 = this.p0;
            yg2 yg2Var = cl0Var5.g;
            if (yg2Var == null) {
                yg2Var = new yg2(b2, z);
                cl0Var5.g = yg2Var;
            }
            CancellationSignal cancellationSignal2 = (CancellationSignal) yg2Var.b;
            if (cancellationSignal2 == null) {
                cancellationSignal2 = sb1.b();
                yg2Var.b = cancellationSignal2;
            }
            qk0 qk0Var = new qk0((byte) 0);
            cl0 cl0Var6 = this.p0;
            r60 r60Var = cl0Var6.f;
            if (r60Var == null) {
                r60Var = new r60(new al0(cl0Var6));
                cl0Var6.f = r60Var;
            }
            BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback = r60Var.a;
            if (biometricPrompt$AuthenticationCallback == null) {
                biometricPrompt$AuthenticationCallback = o60.a(r60Var.c);
                r60Var.a = biometricPrompt$AuthenticationCallback;
            }
            try {
                if (b3 == null) {
                    nk0.b(c2, cancellationSignal2, qk0Var, biometricPrompt$AuthenticationCallback);
                } else {
                    nk0.a(c2, b3, cancellationSignal2, qk0Var, biometricPrompt$AuthenticationCallback);
                }
                return;
            } catch (NullPointerException e) {
                Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", e);
                U(1, n != null ? n.getString(R.string.default_error_msg) : "");
                return;
            }
        }
        Context applicationContext = K().getApplicationContext();
        FingerprintManager c3 = ri4.c(applicationContext);
        if (c3 == null || !ri4.e(c3)) {
            i = 12;
        } else {
            FingerprintManager c4 = ri4.c(applicationContext);
            i = (c4 == null || !ri4.d(c4)) ? 11 : 0;
        }
        if (i != 0) {
            U(i, dwh.a(applicationContext, i));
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
            this.o0.postDelayed(new jk0(this, (byte) 1), 500L);
            pi4 pi4Var = new pi4();
            uq4 p = p();
            pi4Var.B0 = false;
            pi4Var.C0 = true;
            cf0 cf0Var = new cf0(p);
            cf0Var.o = true;
            cf0Var.f(0, pi4Var, "androidx.biometric.FingerprintDialogFragment");
            cf0Var.e(false, true);
            cl0 cl0Var7 = this.p0;
            cl0Var7.j = (byte) 0;
            xk0 xk0Var = cl0Var7.e;
            if (xk0Var != null) {
                Cipher cipher = xk0Var.b;
                if (cipher != null) {
                    qg2Var = new qg2(cipher);
                } else {
                    Signature signature = xk0Var.a;
                    if (signature != null) {
                        qg2Var = new qg2(signature);
                    } else {
                        Mac mac = xk0Var.c;
                        if (mac != null) {
                            qg2Var = new qg2(mac);
                        } else if (Build.VERSION.SDK_INT >= 30 && xk0Var.d != null) {
                            Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
                        }
                    }
                }
            }
            cl0 cl0Var8 = this.p0;
            yg2 yg2Var2 = cl0Var8.g;
            if (yg2Var2 == null) {
                yg2Var2 = new yg2(b2, z);
                cl0Var8.g = yg2Var2;
            }
            n41 n41Var = (n41) yg2Var2.c;
            if (n41Var == null) {
                n41Var = new n41(b);
                yg2Var2.c = n41Var;
            }
            cl0 cl0Var9 = this.p0;
            r60 r60Var2 = cl0Var9.f;
            if (r60Var2 == null) {
                r60Var2 = new r60(new al0(cl0Var9));
                cl0Var9.f = r60Var2;
            }
            mm9 mm9Var = r60Var2.b;
            if (mm9Var == null) {
                mm9Var = new mm9((Object) r60Var2, (byte) 8);
                r60Var2.b = mm9Var;
            }
            try {
                synchronized (n41Var) {
                    if (((CancellationSignal) n41Var.c) == null) {
                        CancellationSignal cancellationSignal3 = new CancellationSignal();
                        n41Var.c = cancellationSignal3;
                        if (n41Var.b) {
                            cancellationSignal3.cancel();
                        }
                    }
                    cancellationSignal = (CancellationSignal) n41Var.c;
                }
                FingerprintManager c5 = ri4.c(applicationContext);
                if (c5 != null) {
                    ri4.a(c5, ri4.g(qg2Var), cancellationSignal, new qi4(mm9Var));
                }
            } catch (NullPointerException e2) {
                Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e2);
                U(1, dwh.a(applicationContext, 1));
            }
        }
    }

    @Override // sp4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        if (i == 1) {
            this.p0.m = false;
            if (i2 == -1) {
                W(new wk0(null, 1));
            } else {
                U(10, q(R.string.generic_error_user_canceled));
            }
        }
    }

    @Override // sp4
    public final void z(Bundle bundle) {
        super.z(bundle);
        if (k() == null) {
            return;
        }
        cl0 cl0Var = (cl0) new pqf(k()).a(cl0.class);
        this.p0 = cl0Var;
        sk7 sk7Var = cl0Var.p;
        if (sk7Var == null) {
            sk7Var = new sk7();
            cl0Var.p = sk7Var;
        }
        byte b = 0;
        sk7Var.d(this, new kk0(this, b));
        cl0 cl0Var2 = this.p0;
        sk7 sk7Var2 = cl0Var2.q;
        if (sk7Var2 == null) {
            sk7Var2 = new sk7();
            cl0Var2.q = sk7Var2;
        }
        sk7Var2.d(this, new lk0(this, b));
        cl0 cl0Var3 = this.p0;
        sk7 sk7Var3 = cl0Var3.r;
        if (sk7Var3 == null) {
            sk7Var3 = new sk7();
            cl0Var3.r = sk7Var3;
        }
        sk7Var3.d(this, new mm9((Object) this, (byte) 10));
        cl0 cl0Var4 = this.p0;
        sk7 sk7Var4 = cl0Var4.s;
        if (sk7Var4 == null) {
            sk7Var4 = new sk7();
            cl0Var4.s = sk7Var4;
        }
        sk7Var4.d(this, new t25(this));
        cl0 cl0Var5 = this.p0;
        sk7 sk7Var5 = cl0Var5.t;
        if (sk7Var5 == null) {
            sk7Var5 = new sk7();
            cl0Var5.t = sk7Var5;
        }
        byte b2 = 1;
        sk7Var5.d(this, new kk0(this, b2));
        cl0 cl0Var6 = this.p0;
        sk7 sk7Var6 = cl0Var6.v;
        if (sk7Var6 == null) {
            sk7Var6 = new sk7();
            cl0Var6.v = sk7Var6;
        }
        sk7Var6.d(this, new lk0(this, b2));
    }
}
