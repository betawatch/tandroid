// default package

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class om6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new nm6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        pm6 pm6Var = (pm6) hashMap.get("content-transfer-encoding");
        if ("base64".equals(pm6Var == null ? null : pm6Var.a)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        pm6 pm6Var2 = (pm6) hashMap.get("content-transfer-encoding");
        return "quoted-printable".equalsIgnoreCase(pm6Var2 != null ? pm6Var2.a : null) ? new qm6(bufferedInputStream, (byte) 0) : bufferedInputStream;
    }
}
