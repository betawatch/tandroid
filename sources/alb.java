// default package

import java.io.IOException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class alb extends Exception {
    public final String a;

    public alb(String str, String str2) {
        super(str, null);
        this.a = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String str = this.a;
        return a10.k(new StringBuilder(), super.toString(), str != null ? a10.i("; request-id: ", str) : "");
    }

    public alb(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
