// default package

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class qu6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new pu6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        ru6 ru6Var = (ru6) hashMap.get("content-transfer-encoding");
        if ("base64".equals(ru6Var == null ? null : ru6Var.a)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        ru6 ru6Var2 = (ru6) hashMap.get("content-transfer-encoding");
        return "quoted-printable".equalsIgnoreCase(ru6Var2 != null ? ru6Var2.a : null) ? new su6(bufferedInputStream, (byte) 0) : bufferedInputStream;
    }
}
