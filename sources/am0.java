// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class am0 {
    public String a = null;
    public String b = null;
    public String c = null;
    public byte d = 0;

    public final am0 a() {
        if (TextUtils.isEmpty(this.a)) {
            no6.j("Title must be set and non-empty.");
            return null;
        }
        if (!nyf.c(this.d)) {
            StringBuilder sb = new StringBuilder("Authenticator combination is unsupported on API ");
            sb.append(Build.VERSION.SDK_INT);
            sb.append(": ");
            byte b = this.d;
            sb.append(b != 15 ? b != 255 ? b != 32768 ? b != 32783 ? b != 33023 ? String.valueOf((int) b) : "BIOMETRIC_WEAK | DEVICE_CREDENTIAL" : "BIOMETRIC_STRONG | DEVICE_CREDENTIAL" : "DEVICE_CREDENTIAL" : "BIOMETRIC_WEAK" : "BIOMETRIC_STRONG");
            throw new IllegalArgumentException(sb.toString());
        }
        byte b2 = this.d;
        boolean b3 = b2 != 0 ? nyf.b(b2) : false;
        if (TextUtils.isEmpty(this.c) && !b3) {
            no6.j("Negative text must be set and non-empty.");
            return null;
        }
        if (!TextUtils.isEmpty(this.c) && b3) {
            no6.j("Negative text must not be set if device credential authentication is allowed.");
            return null;
        }
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        byte b4 = this.d;
        am0 am0Var = new am0();
        am0Var.a = str;
        am0Var.b = str2;
        am0Var.c = str3;
        am0Var.d = b4;
        return am0Var;
    }
}
