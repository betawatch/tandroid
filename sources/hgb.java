// default package

import java.io.IOException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class hgb extends Exception {
    public final String a;

    public hgb(String str, String str2) {
        super(str, null);
        this.a = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String str = this.a;
        return b00.k(new StringBuilder(), super.toString(), str != null ? b00.i("; request-id: ", str) : "");
    }

    public hgb(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
