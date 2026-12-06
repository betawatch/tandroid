// default package

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class en6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new dn6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        fn6 fn6Var = (fn6) hashMap.get("content-transfer-encoding");
        if ("base64".equals(fn6Var == null ? null : fn6Var.a)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        fn6 fn6Var2 = (fn6) hashMap.get("content-transfer-encoding");
        return "quoted-printable".equalsIgnoreCase(fn6Var2 != null ? fn6Var2.a : null) ? new gn6(bufferedInputStream, (byte) 0) : bufferedInputStream;
    }
}
