// default package

import java.nio.charset.Charset;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum mp5 {
    c(Charset.forName("ISO-8859-1"), 1),
    d(Charset.forName("UTF-16"), 2),
    e(Charset.forName("UTF-16BE"), 2),
    f(Charset.forName("UTF-8"), 1);

    public final Charset a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    mp5(Charset charset, int i) {
        this.a = charset;
        this.b = i;
    }
}
