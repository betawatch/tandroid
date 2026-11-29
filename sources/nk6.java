// default package

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class nk6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new mk6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        ok6 ok6Var = (ok6) hashMap.get("content-transfer-encoding");
        if ("base64".equals(ok6Var == null ? null : ok6Var.a)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        ok6 ok6Var2 = (ok6) hashMap.get("content-transfer-encoding");
        return "quoted-printable".equalsIgnoreCase(ok6Var2 != null ? ok6Var2.a : null) ? new pk6(bufferedInputStream, (byte) 0) : bufferedInputStream;
    }
}
