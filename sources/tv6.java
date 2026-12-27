// default package

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tv6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new sv6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        uv6 uv6Var = (uv6) hashMap.get("content-transfer-encoding");
        if ("base64".equals(uv6Var == null ? null : uv6Var.a)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        uv6 uv6Var2 = (uv6) hashMap.get("content-transfer-encoding");
        return "quoted-printable".equalsIgnoreCase(uv6Var2 != null ? uv6Var2.a : null) ? new vv6(bufferedInputStream, (byte) 0) : bufferedInputStream;
    }
}
