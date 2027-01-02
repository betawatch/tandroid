// default package

import java.io.IOException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class u18 extends IOException {
    public final boolean a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public u18(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static u18 a(String str, Exception exc) {
        return new u18(str, exc, true, 1);
    }

    public static u18 b(String str, Exception exc) {
        return new u18(str, exc, true, 4);
    }

    public static u18 c(String str) {
        return new u18(str, null, true, 8);
    }

    public static u18 d(String str) {
        return new u18(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        return dja.k(sb, this.b, "}");
    }
}
