// default package

import java.io.IOException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class be8 extends IOException {
    public final boolean a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public be8(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static be8 a(String str, Exception exc) {
        return new be8(str, exc, true, 1);
    }

    public static be8 b(String str, Exception exc) {
        return new be8(str, exc, true, 4);
    }

    public static be8 c(String str) {
        return new be8(str, null, true, 8);
    }

    public static be8 d(String str) {
        return new be8(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        return bxb.j(sb, this.b, "}");
    }
}
