// default package

import java.io.IOException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class s68 extends IOException {
    public final boolean a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public s68(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static s68 a(String str, Exception exc) {
        return new s68(str, exc, true, 1);
    }

    public static s68 b(String str, Exception exc) {
        return new s68(str, exc, true, 4);
    }

    public static s68 c(String str) {
        return new s68(str, null, true, 8);
    }

    public static s68 d(String str) {
        return new s68(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        return ms9.k(sb, this.b, "}");
    }
}
