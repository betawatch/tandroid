// default package

import java.io.IOException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class k48 extends IOException {
    public final boolean a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public k48(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static k48 a(String str, Exception exc) {
        return new k48(str, exc, true, 1);
    }

    public static k48 b(String str, Exception exc) {
        return new k48(str, exc, true, 4);
    }

    public static k48 c(String str) {
        return new k48(str, null, true, 8);
    }

    public static k48 d(String str) {
        return new k48(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        return loa.l(sb, this.b, "}");
    }
}
