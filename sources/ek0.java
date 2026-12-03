// default package

import android.app.KeyguardManager;
import android.content.Context;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ek0 {
    public final dk0 a;
    public final BiometricManager b;
    public final dk0 c;

    public ek0(dk0 dk0Var) {
        Context context = dk0Var.a;
        this.a = dk0Var;
        int i = Build.VERSION.SDK_INT;
        this.b = i >= 29 ? bk0.b(context) : null;
        this.c = i <= 29 ? new dk0(context, (byte) 1) : null;
    }

    public final int a(int i) {
        BiometricPrompt.CryptoObject b;
        int i2 = Build.VERSION.SDK_INT;
        int i3 = 1;
        if (i2 >= 30) {
            BiometricManager biometricManager = this.b;
            if (biometricManager != null) {
                return ck0.a(biometricManager, i);
            }
            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
            return 1;
        }
        if (!dzd.c(i)) {
            return -2;
        }
        if (i != 0) {
            dk0 dk0Var = this.a;
            Context context = dk0Var.a;
            if (q16.a(context) != null) {
                int i4 = 0;
                if (dzd.b(i)) {
                    KeyguardManager a = q16.a(context);
                    return a == null ? false : q16.b(a) ? 0 : 11;
                }
                if (i2 != 29) {
                    if (i2 != 28) {
                        return b();
                    }
                    if (context == null || context.getPackageManager() == null || !oz7.a(context.getPackageManager())) {
                        return 12;
                    }
                    KeyguardManager a2 = q16.a(dk0Var.a);
                    return !(a2 == null ? false : q16.b(a2)) ? b() : b() == 0 ? 0 : -1;
                }
                if ((i & es7.d4) == 255) {
                    BiometricManager biometricManager2 = this.b;
                    if (biometricManager2 != null) {
                        return bk0.a(biometricManager2);
                    }
                    Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                    return 1;
                }
                Method c = bk0.c();
                if (c != null && (b = sme.b(sme.a())) != null) {
                    try {
                        Object invoke = c.invoke(this.b, b);
                        if (invoke instanceof Integer) {
                            return ((Integer) invoke).intValue();
                        }
                        Log.w("BiometricManager", "Invalid return type for canAuthenticate(CryptoObject).");
                    } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                        Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e);
                    }
                }
                BiometricManager biometricManager3 = this.b;
                if (biometricManager3 == null) {
                    Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                } else {
                    i3 = bk0.a(biometricManager3);
                }
                String str = Build.MODEL;
                if (Build.VERSION.SDK_INT < 30 && str != null) {
                    for (String str2 : context.getResources().getStringArray(R.array.assume_strong_biometrics_models)) {
                        if (str.equals(str2)) {
                            return i3;
                        }
                    }
                }
                if (i3 != 0) {
                    return i3;
                }
                KeyguardManager a3 = q16.a(dk0Var.a);
                if (!(a3 == null ? false : q16.b(a3))) {
                    i4 = b();
                } else if (b() != 0) {
                    i4 = -1;
                }
                return i4;
            }
        }
        return 12;
    }

    public final int b() {
        dk0 dk0Var = this.c;
        if (dk0Var == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        Context context = dk0Var.a;
        FingerprintManager c = wk4.c(context);
        if (c == null || !wk4.e(c)) {
            return 12;
        }
        FingerprintManager c2 = wk4.c(context);
        return (c2 == null || !wk4.d(c2)) ? 11 : 0;
    }
}
