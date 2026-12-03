// default package

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class nm6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new mm6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        om6 om6Var = (om6) hashMap.get("content-transfer-encoding");
        if ("base64".equals(om6Var == null ? null : om6Var.a)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        om6 om6Var2 = (om6) hashMap.get("content-transfer-encoding");
        return "quoted-printable".equalsIgnoreCase(om6Var2 != null ? om6Var2.a : null) ? new pm6(bufferedInputStream, (byte) 0) : bufferedInputStream;
    }
}
