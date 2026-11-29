// default package

import java.io.IOException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class q08 extends IOException {
    public final boolean a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public q08(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static q08 a(String str, Exception exc) {
        return new q08(str, exc, true, 1);
    }

    public static q08 b(String str, Exception exc) {
        return new q08(str, exc, true, 4);
    }

    public static q08 c(String str) {
        return new q08(str, null, true, 8);
    }

    public static q08 d(String str) {
        return new q08(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        return mk9.l(sb, this.b, "}");
    }
}
