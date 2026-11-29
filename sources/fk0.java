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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class fk0 {
    public final ek0 a;
    public final BiometricManager b;
    public final a54 c;

    public fk0(ek0 ek0Var) {
        Context context = ek0Var.a;
        this.a = ek0Var;
        int i = Build.VERSION.SDK_INT;
        this.b = i >= 29 ? ck0.b(context) : null;
        this.c = i <= 29 ? new a54((Object) context, (byte) 2) : null;
    }

    public final int a(int i) {
        BiometricPrompt.CryptoObject b;
        int i2 = Build.VERSION.SDK_INT;
        int i3 = 1;
        if (i2 >= 30) {
            BiometricManager biometricManager = this.b;
            if (biometricManager != null) {
                return dk0.a(biometricManager, i);
            }
            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
            return 1;
        }
        if (!xud.c(i)) {
            return -2;
        }
        if (i != 0) {
            ek0 ek0Var = this.a;
            Context context = ek0Var.a;
            if (pz5.a(context) != null) {
                int i4 = 0;
                if (xud.b(i)) {
                    KeyguardManager a = pz5.a(context);
                    return a == null ? false : pz5.b(a) ? 0 : 11;
                }
                if (i2 != 29) {
                    if (i2 != 28) {
                        return b();
                    }
                    if (context == null || context.getPackageManager() == null || !ww7.a(context.getPackageManager())) {
                        return 12;
                    }
                    KeyguardManager a2 = pz5.a(ek0Var.a);
                    return !(a2 == null ? false : pz5.b(a2)) ? b() : b() == 0 ? 0 : -1;
                }
                if ((i & op7.d4) == 255) {
                    BiometricManager biometricManager2 = this.b;
                    if (biometricManager2 != null) {
                        return ck0.a(biometricManager2);
                    }
                    Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                    return 1;
                }
                Method c = ck0.c();
                if (c != null && (b = cje.b(cje.a())) != null) {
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
                    i3 = ck0.a(biometricManager3);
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
                KeyguardManager a3 = pz5.a(ek0Var.a);
                if (!(a3 == null ? false : pz5.b(a3))) {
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
        a54 a54Var = this.c;
        if (a54Var == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        Context context = (Context) a54Var.b;
        FingerprintManager c = ij4.c(context);
        if (c == null || !ij4.e(c)) {
            return 12;
        }
        FingerprintManager c2 = ij4.c(context);
        return (c2 == null || !ij4.d(c2)) ? 11 : 0;
    }
}
