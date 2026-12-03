// default package

import java.io.IOException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class f38 extends IOException {
    public final boolean a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public f38(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static f38 a(String str, Exception exc) {
        return new f38(str, exc, true, 1);
    }

    public static f38 b(String str, Exception exc) {
        return new f38(str, exc, true, 4);
    }

    public static f38 c(String str) {
        return new f38(str, null, true, 8);
    }

    public static f38 d(String str) {
        return new f38(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        return cn9.l(sb, this.b, "}");
    }
}
