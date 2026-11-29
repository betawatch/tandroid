// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class ik0 {
    public String a = null;
    public String b = null;
    public String c = null;
    public byte d = 0;

    public final ik0 a() {
        if (TextUtils.isEmpty(this.a)) {
            no5.i("Title must be set and non-empty.");
            return null;
        }
        if (!xud.c(this.d)) {
            StringBuilder sb = new StringBuilder("Authenticator combination is unsupported on API ");
            sb.append(Build.VERSION.SDK_INT);
            sb.append(": ");
            byte b = this.d;
            sb.append(b != 15 ? b != 255 ? b != 32768 ? b != 32783 ? b != 33023 ? String.valueOf((int) b) : "BIOMETRIC_WEAK | DEVICE_CREDENTIAL" : "BIOMETRIC_STRONG | DEVICE_CREDENTIAL" : "DEVICE_CREDENTIAL" : "BIOMETRIC_WEAK" : "BIOMETRIC_STRONG");
            throw new IllegalArgumentException(sb.toString());
        }
        byte b2 = this.d;
        boolean b3 = b2 != 0 ? xud.b(b2) : false;
        if (TextUtils.isEmpty(this.c) && !b3) {
            no5.i("Negative text must be set and non-empty.");
            return null;
        }
        if (!TextUtils.isEmpty(this.c) && b3) {
            no5.i("Negative text must not be set if device credential authentication is allowed.");
            return null;
        }
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        byte b4 = this.d;
        ik0 ik0Var = new ik0();
        ik0Var.a = str;
        ik0Var.b = str2;
        ik0Var.c = str3;
        ik0Var.d = b4;
        return ik0Var;
    }
}
