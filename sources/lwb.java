// default package

import java.io.IOException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class lwb extends Exception {
    public final String a;

    public lwb(String str, String str2) {
        super(str, null);
        this.a = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String str = this.a;
        return w50.k(new StringBuilder(), super.toString(), str != null ? w50.i("; request-id: ", str) : "");
    }

    public lwb(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
