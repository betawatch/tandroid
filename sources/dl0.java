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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dl0 {
    public final cl0 a;
    public final BiometricManager b;
    public final t43 c;

    public dl0(cl0 cl0Var) {
        Context context = cl0Var.a;
        this.a = cl0Var;
        int i = Build.VERSION.SDK_INT;
        this.b = i >= 29 ? al0.b(context) : null;
        this.c = i <= 29 ? new t43(context, (byte) 2) : null;
    }

    public final int a(int i) {
        BiometricPrompt.CryptoObject b;
        int i2 = Build.VERSION.SDK_INT;
        int i3 = 1;
        if (i2 >= 30) {
            BiometricManager biometricManager = this.b;
            if (biometricManager != null) {
                return bl0.a(biometricManager, i);
            }
            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
            return 1;
        }
        if (!lug.c(i)) {
            return -2;
        }
        if (i != 0) {
            cl0 cl0Var = this.a;
            Context context = cl0Var.a;
            if (q46.a(context) != null) {
                int i4 = 0;
                if (lug.b(i)) {
                    KeyguardManager a = q46.a(context);
                    return a == null ? false : q46.b(a) ? 0 : 11;
                }
                if (i2 != 29) {
                    if (i2 != 28) {
                        return b();
                    }
                    if (context == null || context.getPackageManager() == null || !e58.a(context.getPackageManager())) {
                        return 12;
                    }
                    KeyguardManager a2 = q46.a(cl0Var.a);
                    return !(a2 == null ? false : q46.b(a2)) ? b() : b() == 0 ? 0 : -1;
                }
                if ((i & ex7.d4) == 255) {
                    BiometricManager biometricManager2 = this.b;
                    if (biometricManager2 != null) {
                        return al0.a(biometricManager2);
                    }
                    Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                    return 1;
                }
                Method c = al0.c();
                if (c != null && (b = mjh.b(mjh.a())) != null) {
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
                    i3 = al0.a(biometricManager3);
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
                KeyguardManager a3 = q46.a(cl0Var.a);
                if (!(a3 == null ? false : q46.b(a3))) {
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
        t43 t43Var = this.c;
        if (t43Var == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        Context context = t43Var.a;
        FingerprintManager c = ym4.c(context);
        if (c == null || !ym4.e(c)) {
            return 12;
        }
        FingerprintManager c2 = ym4.c(context);
        return (c2 == null || !ym4.d(c2)) ? 11 : 0;
    }
}
