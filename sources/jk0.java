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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jk0 {
    public final ik0 a;
    public final BiometricManager b;
    public final al0 c;

    public jk0(ik0 ik0Var) {
        Context context = ik0Var.a;
        this.a = ik0Var;
        int i = Build.VERSION.SDK_INT;
        this.b = i >= 29 ? gk0.b(context) : null;
        this.c = i <= 29 ? new al0(context, (byte) 1) : null;
    }

    public final int a(int i) {
        BiometricPrompt.CryptoObject b;
        int i2 = Build.VERSION.SDK_INT;
        int i3 = 1;
        if (i2 >= 30) {
            BiometricManager biometricManager = this.b;
            if (biometricManager != null) {
                return hk0.a(biometricManager, i);
            }
            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
            return 1;
        }
        if (!x0e.c(i)) {
            return -2;
        }
        if (i != 0) {
            ik0 ik0Var = this.a;
            Context context = ik0Var.a;
            if (e26.a(context) != null) {
                int i4 = 0;
                if (x0e.b(i)) {
                    KeyguardManager a = e26.a(context);
                    return a == null ? false : e26.b(a) ? 0 : 11;
                }
                if (i2 != 29) {
                    if (i2 != 28) {
                        return b();
                    }
                    if (context == null || context.getPackageManager() == null || !c18.a(context.getPackageManager())) {
                        return 12;
                    }
                    KeyguardManager a2 = e26.a(ik0Var.a);
                    return !(a2 == null ? false : e26.b(a2)) ? b() : b() == 0 ? 0 : -1;
                }
                if ((i & yt7.d4) == 255) {
                    BiometricManager biometricManager2 = this.b;
                    if (biometricManager2 != null) {
                        return gk0.a(biometricManager2);
                    }
                    Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                    return 1;
                }
                Method c = gk0.c();
                if (c != null && (b = noe.b(noe.a())) != null) {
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
                    i3 = gk0.a(biometricManager3);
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
                KeyguardManager a3 = e26.a(ik0Var.a);
                if (!(a3 == null ? false : e26.b(a3))) {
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
        al0 al0Var = this.c;
        if (al0Var == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        Context context = al0Var.a;
        FingerprintManager c = il4.c(context);
        if (c == null || !il4.e(c)) {
            return 12;
        }
        FingerprintManager c2 = il4.c(context);
        return (c2 == null || !il4.d(c2)) ? 11 : 0;
    }
}
