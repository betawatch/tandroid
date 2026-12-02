// default package

import java.io.IOException;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
