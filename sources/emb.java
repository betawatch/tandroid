// default package

import java.io.IOException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class emb extends Exception {
    public final String a;

    public emb(String str, String str2) {
        super(str, null);
        this.a = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String str = this.a;
        return k10.k(new StringBuilder(), super.toString(), str != null ? k10.i("; request-id: ", str) : "");
    }

    public emb(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
