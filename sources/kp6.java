// default package

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class kp6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new jp6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        lp6 lp6Var = (lp6) hashMap.get("content-transfer-encoding");
        if ("base64".equals(lp6Var == null ? null : lp6Var.a)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        lp6 lp6Var2 = (lp6) hashMap.get("content-transfer-encoding");
        return "quoted-printable".equalsIgnoreCase(lp6Var2 != null ? lp6Var2.a : null) ? new mp6(bufferedInputStream, (byte) 0) : bufferedInputStream;
    }
}
