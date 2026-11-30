// default package

import java.io.IOException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class e08 extends IOException {
    public final boolean a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public e08(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static e08 a(String str, Exception exc) {
        return new e08(str, exc, true, 1);
    }

    public static e08 b(String str, Exception exc) {
        return new e08(str, exc, true, 4);
    }

    public static e08 c(String str) {
        return new e08(str, null, true, 8);
    }

    public static e08 d(String str) {
        return new e08(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        return ck9.l(sb, this.b, "}");
    }
}
