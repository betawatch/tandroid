// default package

import java.io.IOException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class c68 extends IOException {
    public final boolean a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public c68(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static c68 a(String str, Exception exc) {
        return new c68(str, exc, true, 1);
    }

    public static c68 b(String str, Exception exc) {
        return new c68(str, exc, true, 4);
    }

    public static c68 c(String str) {
        return new c68(str, null, true, 8);
    }

    public static c68 d(String str) {
        return new c68(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        return op9.l(sb, this.b, "}");
    }
}
