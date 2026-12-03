// default package

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class pm6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new om6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        qm6 qm6Var = (qm6) hashMap.get("content-transfer-encoding");
        if ("base64".equals(qm6Var == null ? null : qm6Var.a)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        qm6 qm6Var2 = (qm6) hashMap.get("content-transfer-encoding");
        return "quoted-printable".equalsIgnoreCase(qm6Var2 != null ? qm6Var2.a : null) ? new rm6(bufferedInputStream, (byte) 0) : bufferedInputStream;
    }
}
