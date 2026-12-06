// default package

import java.io.IOException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class ilb extends Exception {
    public final String a;

    public ilb(String str, String str2) {
        super(str, null);
        this.a = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String str = this.a;
        return f10.k(new StringBuilder(), super.toString(), str != null ? f10.i("; request-id: ", str) : "");
    }

    public ilb(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
