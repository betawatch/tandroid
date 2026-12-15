// default package

import java.io.IOException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class lnb extends Exception {
    public final String a;

    public lnb(String str, String str2) {
        super(str, null);
        this.a = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String str = this.a;
        return o40.l(new StringBuilder(), super.toString(), str != null ? o40.j("; request-id: ", str) : "");
    }

    public lnb(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
