// default package

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class sj6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new rj6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        tj6 tj6Var = (tj6) hashMap.get("content-transfer-encoding");
        if ("base64".equals(tj6Var == null ? null : tj6Var.a)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        tj6 tj6Var2 = (tj6) hashMap.get("content-transfer-encoding");
        return "quoted-printable".equalsIgnoreCase(tj6Var2 != null ? tj6Var2.a : null) ? new uj6(bufferedInputStream, (byte) 0) : bufferedInputStream;
    }
}
