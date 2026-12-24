// default package

import java.io.IOException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class qxb extends Exception {
    public final String a;

    public qxb(String str, String str2) {
        super(str, null);
        this.a = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String str = this.a;
        return y50.k(new StringBuilder(), super.toString(), str != null ? y50.i("; request-id: ", str) : "");
    }

    public qxb(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
