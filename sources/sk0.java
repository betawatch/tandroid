// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class sk0 {
    public String a = null;
    public String b = null;
    public String c = null;
    public byte d = 0;

    public final sk0 a() {
        if (TextUtils.isEmpty(this.a)) {
            ih6.i("Title must be set and non-empty.");
            return null;
        }
        if (!j1e.c(this.d)) {
            StringBuilder sb = new StringBuilder("Authenticator combination is unsupported on API ");
            sb.append(Build.VERSION.SDK_INT);
            sb.append(": ");
            byte b = this.d;
            sb.append(b != 15 ? b != 255 ? b != 32768 ? b != 32783 ? b != 33023 ? String.valueOf((int) b) : "BIOMETRIC_WEAK | DEVICE_CREDENTIAL" : "BIOMETRIC_STRONG | DEVICE_CREDENTIAL" : "DEVICE_CREDENTIAL" : "BIOMETRIC_WEAK" : "BIOMETRIC_STRONG");
            throw new IllegalArgumentException(sb.toString());
        }
        byte b2 = this.d;
        boolean b3 = b2 != 0 ? j1e.b(b2) : false;
        if (TextUtils.isEmpty(this.c) && !b3) {
            ih6.i("Negative text must be set and non-empty.");
            return null;
        }
        if (!TextUtils.isEmpty(this.c) && b3) {
            ih6.i("Negative text must not be set if device credential authentication is allowed.");
            return null;
        }
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        byte b4 = this.d;
        sk0 sk0Var = new sk0();
        sk0Var.a = str;
        sk0Var.b = str2;
        sk0Var.c = str3;
        sk0Var.d = b4;
        return sk0Var;
    }
}
