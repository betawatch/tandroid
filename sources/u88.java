// default package

import java.io.IOException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class u88 extends IOException {
    public final boolean a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public u88(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static u88 a(String str, Exception exc) {
        return new u88(str, exc, true, 1);
    }

    public static u88 b(String str, Exception exc) {
        return new u88(str, exc, true, 4);
    }

    public static u88 c(String str) {
        return new u88(str, null, true, 8);
    }

    public static u88 d(String str) {
        return new u88(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        return mob.k(sb, this.b, "}");
    }
}
