// default package

import android.net.Uri;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class pw6 {
    public static final String b;
    public final Uri a;

    static {
        String str = hic.a;
        b = "0";
    }

    public pw6(gj4 gj4Var) {
        this.a = (Uri) gj4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof pw6) && this.a.equals(((pw6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
