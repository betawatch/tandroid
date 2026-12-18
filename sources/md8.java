// default package

import java.io.IOException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class md8 extends IOException {
    public final boolean a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public md8(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static md8 a(String str, Exception exc) {
        return new md8(str, exc, true, 1);
    }

    public static md8 b(String str, Exception exc) {
        return new md8(str, exc, true, 4);
    }

    public static md8 c(String str) {
        return new md8(str, null, true, 8);
    }

    public static md8 d(String str) {
        return new md8(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        return cyb.h(sb, this.b, "}");
    }
}
