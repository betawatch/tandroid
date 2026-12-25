// default package

import java.io.IOException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class swb extends Exception {
    public final String a;

    public swb(String str, String str2) {
        super(str, null);
        this.a = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String str = this.a;
        return y50.k(new StringBuilder(), super.toString(), str != null ? y50.i("; request-id: ", str) : "");
    }

    public swb(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
