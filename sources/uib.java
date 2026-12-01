// default package

import java.io.IOException;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
