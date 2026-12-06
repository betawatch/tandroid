// default package

import java.io.IOException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class u48 extends IOException {
    public final boolean a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public u48(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static u48 a(String str, Exception exc) {
        return new u48(str, exc, true, 1);
    }

    public static u48 b(String str, Exception exc) {
        return new u48(str, exc, true, 4);
    }

    public static u48 c(String str) {
        return new u48(str, null, true, 8);
    }

    public static u48 d(String str) {
        return new u48(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        return to9.l(sb, this.b, "}");
    }
}
