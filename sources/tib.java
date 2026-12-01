// default package

import java.io.IOException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class tib extends Exception {
    public final String a;

    public tib(String str, String str2) {
        super(str, null);
        this.a = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String str = this.a;
        return m00.k(new StringBuilder(), super.toString(), str != null ? m00.i("; request-id: ", str) : "");
    }

    public tib(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
