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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class dk0 {
    public final ck0 a;
    public final BiometricManager b;
    public final ck0 c;

    public dk0(ck0 ck0Var) {
        Context context = ck0Var.a;
        this.a = ck0Var;
        int i = Build.VERSION.SDK_INT;
        this.b = i >= 29 ? ak0.b(context) : null;
        this.c = i <= 29 ? new ck0(context, (byte) 1) : null;
    }

    public final int a(int i) {
        BiometricPrompt.CryptoObject b;
        int i2 = Build.VERSION.SDK_INT;
        int i3 = 1;
        if (i2 >= 30) {
            BiometricManager biometricManager = this.b;
            if (biometricManager != null) {
                return bk0.a(biometricManager, i);
            }
            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
            return 1;
        }
        if (!dzd.c(i)) {
            return -2;
        }
        if (i != 0) {
            ck0 ck0Var = this.a;
            Context context = ck0Var.a;
            if (o16.a(context) != null) {
                int i4 = 0;
                if (dzd.b(i)) {
                    KeyguardManager a = o16.a(context);
                    return a == null ? false : o16.b(a) ? 0 : 11;
                }
                if (i2 != 29) {
                    if (i2 != 28) {
                        return b();
                    }
                    if (context == null || context.getPackageManager() == null || !nz7.a(context.getPackageManager())) {
                        return 12;
                    }
                    KeyguardManager a2 = o16.a(ck0Var.a);
                    return !(a2 == null ? false : o16.b(a2)) ? b() : b() == 0 ? 0 : -1;
                }
                if ((i & ds7.d4) == 255) {
                    BiometricManager biometricManager2 = this.b;
                    if (biometricManager2 != null) {
                        return ak0.a(biometricManager2);
                    }
                    Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                    return 1;
                }
                Method c = ak0.c();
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
                    i3 = ak0.a(biometricManager3);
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
                KeyguardManager a3 = o16.a(ck0Var.a);
                if (!(a3 == null ? false : o16.b(a3))) {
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
        ck0 ck0Var = this.c;
        if (ck0Var == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        Context context = ck0Var.a;
        FingerprintManager c = vk4.c(context);
        if (c == null || !vk4.e(c)) {
            return 12;
        }
        FingerprintManager c2 = vk4.c(context);
        return (c2 == null || !vk4.d(c2)) ? 11 : 0;
    }
}
