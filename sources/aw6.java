// default package

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class aw6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new zv6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        bw6 bw6Var = (bw6) hashMap.get("content-transfer-encoding");
        if ("base64".equals(bw6Var == null ? null : bw6Var.a)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        bw6 bw6Var2 = (bw6) hashMap.get("content-transfer-encoding");
        return "quoted-printable".equalsIgnoreCase(bw6Var2 != null ? bw6Var2.a : null) ? new cw6(bufferedInputStream, (byte) 0) : bufferedInputStream;
    }
}
