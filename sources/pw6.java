// default package

import android.net.Uri;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
