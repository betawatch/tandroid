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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ok0 {
    public final nk0 a;
    public final BiometricManager b;
    public final fl0 c;

    public ok0(nk0 nk0Var) {
        Context context = nk0Var.a;
        this.a = nk0Var;
        int i = Build.VERSION.SDK_INT;
        this.b = i >= 29 ? lk0.b(context) : null;
        this.c = i <= 29 ? new fl0(context, (byte) 1) : null;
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
        if (!q1e.c(i)) {
            return -2;
        }
        if (i != 0) {
            nk0 nk0Var = this.a;
            Context context = nk0Var.a;
            if (j36.a(context) != null) {
                int i4 = 0;
                if (q1e.b(i)) {
                    KeyguardManager a = j36.a(context);
                    return a == null ? false : j36.b(a) ? 0 : 11;
                }
                if (i2 != 29) {
                    if (i2 != 28) {
                        return b();
                    }
                    if (context == null || context.getPackageManager() == null || !h28.a(context.getPackageManager())) {
                        return 12;
                    }
                    KeyguardManager a2 = j36.a(nk0Var.a);
                    return !(a2 == null ? false : j36.b(a2)) ? b() : b() == 0 ? 0 : -1;
                }
                if ((i & dv7.d4) == 255) {
                    BiometricManager biometricManager2 = this.b;
                    if (biometricManager2 != null) {
                        return lk0.a(biometricManager2);
                    }
                    Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                    return 1;
                }
                Method c = lk0.c();
                if (c != null && (b = gpe.b(gpe.a())) != null) {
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
                KeyguardManager a3 = j36.a(nk0Var.a);
                if (!(a3 == null ? false : j36.b(a3))) {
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
        fl0 fl0Var = this.c;
        if (fl0Var == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        Context context = fl0Var.a;
        FingerprintManager c = ml4.c(context);
        if (c == null || !ml4.e(c)) {
            return 12;
        }
        FingerprintManager c2 = ml4.c(context);
        return (c2 == null || !ml4.d(c2)) ? 11 : 0;
    }
}
