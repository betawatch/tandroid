// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class dm0 {
    public String a = null;
    public String b = null;
    public String c = null;
    public byte d = 0;

    public final dm0 a() {
        if (TextUtils.isEmpty(this.a)) {
            to6.k("Title must be set and non-empty.");
            return null;
        }
        if (!mfe.c(this.d)) {
            StringBuilder sb = new StringBuilder("Authenticator combination is unsupported on API ");
            sb.append(Build.VERSION.SDK_INT);
            sb.append(": ");
            byte b = this.d;
            sb.append(b != 15 ? b != 255 ? b != 32768 ? b != 32783 ? b != 33023 ? String.valueOf((int) b) : "BIOMETRIC_WEAK | DEVICE_CREDENTIAL" : "BIOMETRIC_STRONG | DEVICE_CREDENTIAL" : "DEVICE_CREDENTIAL" : "BIOMETRIC_WEAK" : "BIOMETRIC_STRONG");
            throw new IllegalArgumentException(sb.toString());
        }
        byte b2 = this.d;
        boolean b3 = b2 != 0 ? mfe.b(b2) : false;
        if (TextUtils.isEmpty(this.c) && !b3) {
            to6.k("Negative text must be set and non-empty.");
            return null;
        }
        if (!TextUtils.isEmpty(this.c) && b3) {
            to6.k("Negative text must not be set if device credential authentication is allowed.");
            return null;
        }
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        byte b4 = this.d;
        dm0 dm0Var = new dm0();
        dm0Var.a = str;
        dm0Var.b = str2;
        dm0Var.c = str3;
        dm0Var.d = b4;
        return dm0Var;
    }
}
