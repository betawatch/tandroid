// default package

import java.io.IOException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class snb extends Exception {
    public final String a;

    public snb(String str, String str2) {
        super(str, null);
        this.a = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String str = this.a;
        return o40.l(new StringBuilder(), super.toString(), str != null ? o40.j("; request-id: ", str) : "");
    }

    public snb(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
