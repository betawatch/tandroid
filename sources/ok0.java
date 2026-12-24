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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ok0 {
    public final nk0 a;
    public final BiometricManager b;
    public final zd3 c;

    public ok0(nk0 nk0Var) {
        Context context = nk0Var.a;
        this.a = nk0Var;
        int i = Build.VERSION.SDK_INT;
        this.b = i >= 29 ? lk0.b(context) : null;
        this.c = i <= 29 ? new zd3(context) : null;
    }

    public final int a(int i) {
        BiometricPrompt.CryptoObject b;
        int i2 = Build.VERSION.SDK_INT;
        int i3 = 1;
        if (i2 >= 30) {
            BiometricManager biometricManager = this.b;
            if (biometricManager != null) {
                return mk0.a(biometricManager, i);
            }
            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
            return 1;
        }
        if (!c6e.c(i)) {
            return -2;
        }
        if (i != 0) {
            nk0 nk0Var = this.a;
            Context context = nk0Var.a;
            if (t46.a(context) != null) {
                int i4 = 0;
                if (c6e.b(i)) {
                    KeyguardManager a = t46.a(context);
                    return a == null ? false : t46.b(a) ? 0 : 11;
                }
                if (i2 != 29) {
                    if (i2 != 28) {
                        return b();
                    }
                    if (context == null || context.getPackageManager() == null || !u48.a(context.getPackageManager())) {
                        return 12;
                    }
                    KeyguardManager a2 = t46.a(nk0Var.a);
                    return !(a2 == null ? false : t46.b(a2)) ? b() : b() == 0 ? 0 : -1;
                }
                if ((i & xw7.d4) == 255) {
                    BiometricManager biometricManager2 = this.b;
                    if (biometricManager2 != null) {
                        return lk0.a(biometricManager2);
                    }
                    Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                    return 1;
                }
                Method c = lk0.c();
                if (c != null && (b = jue.b(jue.a())) != null) {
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
                    i3 = lk0.a(biometricManager3);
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
                KeyguardManager a3 = t46.a(nk0Var.a);
                if (!(a3 == null ? false : t46.b(a3))) {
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
        zd3 zd3Var = this.c;
        if (zd3Var == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        Context context = (Context) zd3Var.a;
        FingerprintManager c = xl4.c(context);
        if (c == null || !xl4.e(c)) {
            return 12;
        }
        FingerprintManager c2 = xl4.c(context);
        return (c2 == null || !xl4.d(c2)) ? 11 : 0;
    }
}
