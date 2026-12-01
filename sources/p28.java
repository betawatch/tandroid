// default package

import java.io.IOException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class p28 extends IOException {
    public final boolean a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public p28(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static p28 a(String str, Exception exc) {
        return new p28(str, exc, true, 1);
    }

    public static p28 b(String str, Exception exc) {
        return new p28(str, exc, true, 4);
    }

    public static p28 c(String str) {
        return new p28(str, null, true, 8);
    }

    public static p28 d(String str) {
        return new p28(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        return mm9.k(sb, this.b, "}");
    }
}
