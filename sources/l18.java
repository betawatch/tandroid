// default package

import java.io.IOException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class l18 extends IOException {
    public final boolean a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public l18(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static l18 a(String str, Exception exc) {
        return new l18(str, exc, true, 1);
    }

    public static l18 b(String str, Exception exc) {
        return new l18(str, exc, true, 4);
    }

    public static l18 c(String str) {
        return new l18(str, null, true, 8);
    }

    public static l18 d(String str) {
        return new l18(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        return jl9.k(sb, this.b, "}");
    }
}
