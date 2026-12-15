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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class pk0 {
    public final ok0 a;
    public final BiometricManager b;
    public final ok0 c;

    public pk0(ok0 ok0Var) {
        Context context = ok0Var.a;
        this.a = ok0Var;
        int i = Build.VERSION.SDK_INT;
        this.b = i >= 29 ? mk0.b(context) : null;
        this.c = i <= 29 ? new ok0(context, (byte) 1) : null;
    }

    public final int a(int i) {
        BiometricPrompt.CryptoObject b;
        int i2 = Build.VERSION.SDK_INT;
        int i3 = 1;
        if (i2 >= 30) {
            BiometricManager biometricManager = this.b;
            if (biometricManager != null) {
                return nk0.a(biometricManager, i);
            }
            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
            return 1;
        }
        if (!l3e.c(i)) {
            return -2;
        }
        if (i != 0) {
            ok0 ok0Var = this.a;
            Context context = ok0Var.a;
            if (f46.a(context) != null) {
                int i4 = 0;
                if (l3e.b(i)) {
                    KeyguardManager a = f46.a(context);
                    return a == null ? false : f46.b(a) ? 0 : 11;
                }
                if (i2 != 29) {
                    if (i2 != 28) {
                        return b();
                    }
                    if (context == null || context.getPackageManager() == null || !c38.a(context.getPackageManager())) {
                        return 12;
                    }
                    KeyguardManager a2 = f46.a(ok0Var.a);
                    return !(a2 == null ? false : f46.b(a2)) ? b() : b() == 0 ? 0 : -1;
                }
                if ((i & rv7.d4) == 255) {
                    BiometricManager biometricManager2 = this.b;
                    if (biometricManager2 != null) {
                        return mk0.a(biometricManager2);
                    }
                    Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                    return 1;
                }
                Method c = mk0.c();
                if (c != null && (b = lre.b(lre.a())) != null) {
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
                    i3 = mk0.a(biometricManager3);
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
                KeyguardManager a3 = f46.a(ok0Var.a);
                if (!(a3 == null ? false : f46.b(a3))) {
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
        ok0 ok0Var = this.c;
        if (ok0Var == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        Context context = ok0Var.a;
        FingerprintManager c = cm4.c(context);
        if (c == null || !cm4.e(c)) {
            return 12;
        }
        FingerprintManager c2 = cm4.c(context);
        return (c2 == null || !cm4.d(c2)) ? 11 : 0;
    }
}
