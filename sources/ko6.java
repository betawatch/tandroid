// default package

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ko6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new jo6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        lo6 lo6Var = (lo6) hashMap.get("content-transfer-encoding");
        if ("base64".equals(lo6Var == null ? null : lo6Var.a)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        lo6 lo6Var2 = (lo6) hashMap.get("content-transfer-encoding");
        return "quoted-printable".equalsIgnoreCase(lo6Var2 != null ? lo6Var2.a : null) ? new mo6(bufferedInputStream, (byte) 0) : bufferedInputStream;
    }
}
