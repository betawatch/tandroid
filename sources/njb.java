// default package

import java.io.IOException;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class njb extends Exception {
    public final String a;

    public njb(String str, String str2) {
        super(str, null);
        this.a = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String str = this.a;
        return a10.k(new StringBuilder(), super.toString(), str != null ? a10.i("; request-id: ", str) : "");
    }

    public njb(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
