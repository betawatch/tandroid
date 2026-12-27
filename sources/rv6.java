// default package

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rv6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new qv6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        sv6 sv6Var = (sv6) hashMap.get("content-transfer-encoding");
        if ("base64".equals(sv6Var == null ? null : sv6Var.a)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        sv6 sv6Var2 = (sv6) hashMap.get("content-transfer-encoding");
        return "quoted-printable".equalsIgnoreCase(sv6Var2 != null ? sv6Var2.a : null) ? new tv6(bufferedInputStream, (byte) 0) : bufferedInputStream;
    }
}
