// default package

import java.io.IOException;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class g38 extends IOException {
    public final boolean a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public g38(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static g38 a(String str, Exception exc) {
        return new g38(str, exc, true, 1);
    }

    public static g38 b(String str, Exception exc) {
        return new g38(str, exc, true, 4);
    }

    public static g38 c(String str) {
        return new g38(str, null, true, 8);
    }

    public static g38 d(String str) {
        return new g38(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        return dn9.l(sb, this.b, "}");
    }
}
