// default package

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class fp6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new ep6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        gp6 gp6Var = (gp6) hashMap.get("content-transfer-encoding");
        if ("base64".equals(gp6Var == null ? null : gp6Var.a)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        gp6 gp6Var2 = (gp6) hashMap.get("content-transfer-encoding");
        return "quoted-printable".equalsIgnoreCase(gp6Var2 != null ? gp6Var2.a : null) ? new hp6(bufferedInputStream, (byte) 0) : bufferedInputStream;
    }
}
