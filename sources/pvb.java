// default package

import java.io.IOException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class pvb extends Exception {
    public final String a;

    public pvb(String str, String str2) {
        super(str, null);
        this.a = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String str = this.a;
        return y40.k(new StringBuilder(), super.toString(), str != null ? y40.i("; request-id: ", str) : "");
    }

    public pvb(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
