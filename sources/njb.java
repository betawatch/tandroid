// default package

import java.io.IOException;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        return z00.k(new StringBuilder(), super.toString(), str != null ? z00.i("; request-id: ", str) : "");
    }

    public njb(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
