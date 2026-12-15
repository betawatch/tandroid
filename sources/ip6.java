// default package

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ip6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new hp6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        jp6 jp6Var = (jp6) hashMap.get("content-transfer-encoding");
        if ("base64".equals(jp6Var == null ? null : jp6Var.a)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        jp6 jp6Var2 = (jp6) hashMap.get("content-transfer-encoding");
        return "quoted-printable".equalsIgnoreCase(jp6Var2 != null ? jp6Var2.a : null) ? new kp6(bufferedInputStream, (byte) 0) : bufferedInputStream;
    }
}
