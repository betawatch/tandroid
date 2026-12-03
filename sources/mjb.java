// default package

import java.io.IOException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class mjb extends Exception {
    public final String a;

    public mjb(String str, String str2) {
        super(str, null);
        this.a = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String str = this.a;
        return z00.k(new StringBuilder(), super.toString(), str != null ? z00.i("; request-id: ", str) : "");
    }

    public mjb(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
