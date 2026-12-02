// default package

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class tl6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new sl6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        ul6 ul6Var = (ul6) hashMap.get("content-transfer-encoding");
        if ("base64".equals(ul6Var == null ? null : ul6Var.a)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        ul6 ul6Var2 = (ul6) hashMap.get("content-transfer-encoding");
        return "quoted-printable".equalsIgnoreCase(ul6Var2 != null ? ul6Var2.a : null) ? new vl6(bufferedInputStream, (byte) 0) : bufferedInputStream;
    }
}
