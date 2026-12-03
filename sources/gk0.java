// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class gk0 {
    public String a = null;
    public String b = null;
    public String c = null;
    public byte d = 0;

    public final gk0 a() {
        if (TextUtils.isEmpty(this.a)) {
            nf6.i("Title must be set and non-empty.");
            return null;
        }
        if (!dzd.c(this.d)) {
            StringBuilder sb = new StringBuilder("Authenticator combination is unsupported on API ");
            sb.append(Build.VERSION.SDK_INT);
            sb.append(": ");
            byte b = this.d;
            sb.append(b != 15 ? b != 255 ? b != 32768 ? b != 32783 ? b != 33023 ? String.valueOf((int) b) : "BIOMETRIC_WEAK | DEVICE_CREDENTIAL" : "BIOMETRIC_STRONG | DEVICE_CREDENTIAL" : "DEVICE_CREDENTIAL" : "BIOMETRIC_WEAK" : "BIOMETRIC_STRONG");
            throw new IllegalArgumentException(sb.toString());
        }
        byte b2 = this.d;
        boolean b3 = b2 != 0 ? dzd.b(b2) : false;
        if (TextUtils.isEmpty(this.c) && !b3) {
            nf6.i("Negative text must be set and non-empty.");
            return null;
        }
        if (!TextUtils.isEmpty(this.c) && b3) {
            nf6.i("Negative text must not be set if device credential authentication is allowed.");
            return null;
        }
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        byte b4 = this.d;
        gk0 gk0Var = new gk0();
        gk0Var.a = str;
        gk0Var.b = str2;
        gk0Var.c = str3;
        gk0Var.d = b4;
        return gk0Var;
    }
}
