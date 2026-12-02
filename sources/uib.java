// default package

import java.io.IOException;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class uib extends Exception {
    public final String a;

    public uib(String str, String str2) {
        super(str, null);
        this.a = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String str = this.a;
        return m00.k(new StringBuilder(), super.toString(), str != null ? m00.i("; request-id: ", str) : "");
    }

    public uib(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
