// default package

import java.io.IOException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class bf8 extends IOException {
    public final boolean a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public bf8(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static bf8 a(String str, Exception exc) {
        return new bf8(str, exc, true, 1);
    }

    public static bf8 b(String str, Exception exc) {
        return new bf8(str, exc, true, 4);
    }

    public static bf8 c(String str) {
        return new bf8(str, null, true, 8);
    }

    public static bf8 d(String str) {
        return new bf8(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        return xyb.i(sb, this.b, "}");
    }
}
