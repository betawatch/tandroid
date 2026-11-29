// default package

import java.io.IOException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class rgb extends Exception {
    public final String a;

    public rgb(String str, String str2) {
        super(str, null);
        this.a = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String str = this.a;
        return b10.k(new StringBuilder(), super.toString(), str != null ? b10.i("; request-id: ", str) : "");
    }

    public rgb(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
