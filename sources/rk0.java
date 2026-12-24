// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class rk0 {
    public String a = null;
    public String b = null;
    public String c = null;
    public byte d = 0;

    public final rk0 a() {
        if (TextUtils.isEmpty(this.a)) {
            vi6.i("Title must be set and non-empty.");
            return null;
        }
        if (!c6e.c(this.d)) {
            StringBuilder sb = new StringBuilder("Authenticator combination is unsupported on API ");
            sb.append(Build.VERSION.SDK_INT);
            sb.append(": ");
            byte b = this.d;
            sb.append(b != 15 ? b != 255 ? b != 32768 ? b != 32783 ? b != 33023 ? String.valueOf((int) b) : "BIOMETRIC_WEAK | DEVICE_CREDENTIAL" : "BIOMETRIC_STRONG | DEVICE_CREDENTIAL" : "DEVICE_CREDENTIAL" : "BIOMETRIC_WEAK" : "BIOMETRIC_STRONG");
            throw new IllegalArgumentException(sb.toString());
        }
        byte b2 = this.d;
        boolean b3 = b2 != 0 ? c6e.b(b2) : false;
        if (TextUtils.isEmpty(this.c) && !b3) {
            vi6.i("Negative text must be set and non-empty.");
            return null;
        }
        if (!TextUtils.isEmpty(this.c) && b3) {
            vi6.i("Negative text must not be set if device credential authentication is allowed.");
            return null;
        }
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        byte b4 = this.d;
        rk0 rk0Var = new rk0();
        rk0Var.a = str;
        rk0Var.b = str2;
        rk0Var.c = str3;
        rk0Var.d = b4;
        return rk0Var;
    }
}
