// default package

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ul6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new tl6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        vl6 vl6Var = (vl6) hashMap.get("content-transfer-encoding");
        if ("base64".equals(vl6Var == null ? null : vl6Var.a)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        vl6 vl6Var2 = (vl6) hashMap.get("content-transfer-encoding");
        return "quoted-printable".equalsIgnoreCase(vl6Var2 != null ? vl6Var2.a : null) ? new wl6(bufferedInputStream, (byte) 0) : bufferedInputStream;
    }
}
