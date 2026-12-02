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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class qj0 {
    public final pj0 a;
    public final BiometricManager b;
    public final pj0 c;

    public qj0(pj0 pj0Var) {
        Context context = pj0Var.a;
        this.a = pj0Var;
        int i = Build.VERSION.SDK_INT;
        this.b = i >= 29 ? nj0.b(context) : null;
        this.c = i <= 29 ? new pj0(context, false) : null;
    }

    public final int a(int i) {
        BiometricPrompt.CryptoObject b;
        int i2 = Build.VERSION.SDK_INT;
        int i3 = 1;
        if (i2 >= 30) {
            BiometricManager biometricManager = this.b;
            if (biometricManager != null) {
                return oj0.a(biometricManager, i);
            }
            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
            return 1;
        }
        if (!eyd.c(i)) {
            return -2;
        }
        if (i != 0) {
            pj0 pj0Var = this.a;
            Context context = pj0Var.a;
            if (u06.a(context) != null) {
                int i4 = 0;
                if (eyd.b(i)) {
                    KeyguardManager a = u06.a(context);
                    return a == null ? false : u06.b(a) ? 0 : 11;
                }
                if (i2 != 29) {
                    if (i2 != 28) {
                        return b();
                    }
                    if (context == null || context.getPackageManager() == null || !yy7.a(context.getPackageManager())) {
                        return 12;
                    }
                    KeyguardManager a2 = u06.a(pj0Var.a);
                    return !(a2 == null ? false : u06.b(a2)) ? b() : b() == 0 ? 0 : -1;
                }
                if ((i & or7.d4) == 255) {
                    BiometricManager biometricManager2 = this.b;
                    if (biometricManager2 != null) {
                        return nj0.a(biometricManager2);
                    }
                    Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                    return 1;
                }
                Method c = nj0.c();
                if (c != null && (b = ule.b(ule.a())) != null) {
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
                    i3 = nj0.a(biometricManager3);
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
                KeyguardManager a3 = u06.a(pj0Var.a);
                if (!(a3 == null ? false : u06.b(a3))) {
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
        pj0 pj0Var = this.c;
        if (pj0Var == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        Context context = pj0Var.a;
        FingerprintManager c = ck4.c(context);
        if (c == null || !ck4.e(c)) {
            return 12;
        }
        FingerprintManager c2 = ck4.c(context);
        return (c2 == null || !ck4.d(c2)) ? 11 : 0;
    }
}
