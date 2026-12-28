// default package

import java.io.IOException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class c78 extends IOException {
    public final boolean a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public c78(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static c78 a(String str, Exception exc) {
        return new c78(str, exc, true, 1);
    }

    public static c78 b(String str, Exception exc) {
        return new c78(str, exc, true, 4);
    }

    public static c78 c(String str) {
        return new c78(str, null, true, 8);
    }

    public static c78 d(String str) {
        return new c78(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        return emb.k(sb, this.b, "}");
    }
}
