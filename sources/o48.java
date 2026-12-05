// default package

import java.io.IOException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class o48 extends IOException {
    public final boolean a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public o48(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static o48 a(String str, Exception exc) {
        return new o48(str, exc, true, 1);
    }

    public static o48 b(String str, Exception exc) {
        return new o48(str, exc, true, 4);
    }

    public static o48 c(String str) {
        return new o48(str, null, true, 8);
    }

    public static o48 d(String str) {
        return new o48(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        return io9.k(sb, this.b, "}");
    }
}
