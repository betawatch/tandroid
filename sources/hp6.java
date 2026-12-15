// default package

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class hp6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new gp6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        ip6 ip6Var = (ip6) hashMap.get("content-transfer-encoding");
        if ("base64".equals(ip6Var == null ? null : ip6Var.a)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        ip6 ip6Var2 = (ip6) hashMap.get("content-transfer-encoding");
        return "quoted-printable".equalsIgnoreCase(ip6Var2 != null ? ip6Var2.a : null) ? new jp6(bufferedInputStream, (byte) 0) : bufferedInputStream;
    }
}
