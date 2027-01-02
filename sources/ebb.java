// default package

import java.io.IOException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class ebb extends Exception {
    public final String a;

    public ebb(String str, String str2) {
        super(str, null);
        this.a = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String str = this.a;
        return b50.k(new StringBuilder(), super.toString(), str != null ? b50.i("; request-id: ", str) : "");
    }

    public ebb(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
