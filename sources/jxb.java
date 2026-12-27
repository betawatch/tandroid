// default package

import java.io.IOException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class jxb extends Exception {
    public final String a;

    public jxb(String str, String str2) {
        super(str, null);
        this.a = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String str = this.a;
        return w50.k(new StringBuilder(), super.toString(), str != null ? w50.i("; request-id: ", str) : "");
    }

    public jxb(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
