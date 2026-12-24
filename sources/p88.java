// default package

import java.io.IOException;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class p88 extends IOException {
    public final boolean a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public p88(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static p88 a(String str, Exception exc) {
        return new p88(str, exc, true, 1);
    }

    public static p88 b(String str, Exception exc) {
        return new p88(str, exc, true, 4);
    }

    public static p88 c(String str) {
        return new p88(str, null, true, 8);
    }

    public static p88 d(String str) {
        return new p88(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        return nu9.l(sb, this.b, "}");
    }
}
