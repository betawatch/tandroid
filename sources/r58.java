// default package

import java.io.IOException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class r58 extends IOException {
    public final boolean a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public r58(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static r58 a(String str, Exception exc) {
        return new r58(str, exc, true, 1);
    }

    public static r58 b(String str, Exception exc) {
        return new r58(str, exc, true, 4);
    }

    public static r58 c(String str) {
        return new r58(str, null, true, 8);
    }

    public static r58 d(String str) {
        return new r58(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        return gp9.l(sb, this.b, "}");
    }
}
