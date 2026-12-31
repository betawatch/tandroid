// default package

import java.io.IOException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class mgb extends Exception {
    public final String a;

    public mgb(String str, String str2) {
        super(str, null);
        this.a = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String str = this.a;
        return c50.k(new StringBuilder(), super.toString(), str != null ? c50.i("; request-id: ", str) : "");
    }

    public mgb(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
