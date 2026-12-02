// default package

import java.io.IOException;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public class q28 extends IOException {
    public final boolean a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public q28(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static q28 a(String str, Exception exc) {
        return new q28(str, exc, true, 1);
    }

    public static q28 b(String str, Exception exc) {
        return new q28(str, exc, true, 4);
    }

    public static q28 c(String str) {
        return new q28(str, null, true, 8);
    }

    public static q28 d(String str) {
        return new q28(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        return nm9.k(sb, this.b, "}");
    }
}
