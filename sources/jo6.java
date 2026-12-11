// default package

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class jo6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new io6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        ko6 ko6Var = (ko6) hashMap.get("content-transfer-encoding");
        if ("base64".equals(ko6Var == null ? null : ko6Var.a)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        ko6 ko6Var2 = (ko6) hashMap.get("content-transfer-encoding");
        return "quoted-printable".equalsIgnoreCase(ko6Var2 != null ? ko6Var2.a : null) ? new lo6(bufferedInputStream, (byte) 0) : bufferedInputStream;
    }
}
