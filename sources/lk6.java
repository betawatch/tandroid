// default package

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lk6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new kk6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        mk6 mk6Var = (mk6) hashMap.get("content-transfer-encoding");
        if ("base64".equals(mk6Var == null ? null : mk6Var.a)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        mk6 mk6Var2 = (mk6) hashMap.get("content-transfer-encoding");
        return "quoted-printable".equalsIgnoreCase(mk6Var2 != null ? mk6Var2.a : null) ? new nk6(bufferedInputStream, (byte) 0) : bufferedInputStream;
    }
}
