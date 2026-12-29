// default package

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class gq6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new fq6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        hq6 hq6Var = (hq6) hashMap.get("content-transfer-encoding");
        if ("base64".equals(hq6Var == null ? null : hq6Var.a)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        hq6 hq6Var2 = (hq6) hashMap.get("content-transfer-encoding");
        return "quoted-printable".equalsIgnoreCase(hq6Var2 != null ? hq6Var2.a : null) ? new iq6(bufferedInputStream, (byte) 0) : bufferedInputStream;
    }
}
