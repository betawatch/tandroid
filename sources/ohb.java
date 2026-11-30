// default package

import java.io.IOException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class ohb extends Exception {
    public final String a;

    public ohb(String str, String str2) {
        super(str, null);
        this.a = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String str = this.a;
        return b00.k(new StringBuilder(), super.toString(), str != null ? b00.i("; request-id: ", str) : "");
    }

    public ohb(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
