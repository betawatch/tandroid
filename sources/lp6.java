// default package

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class lp6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new kp6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        mp6 mp6Var = (mp6) hashMap.get("content-transfer-encoding");
        if ("base64".equals(mp6Var == null ? null : mp6Var.a)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        mp6 mp6Var2 = (mp6) hashMap.get("content-transfer-encoding");
        return "quoted-printable".equalsIgnoreCase(mp6Var2 != null ? mp6Var2.a : null) ? new np6(bufferedInputStream, (byte) 0) : bufferedInputStream;
    }
}
