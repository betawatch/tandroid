// default package

import android.net.Uri;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class e67 {
    public static final String b;
    public final Uri a;

    static {
        String str = ayc.a;
        b = "0";
    }

    public e67(lo4 lo4Var) {
        this.a = (Uri) lo4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof e67) && this.a.equals(((e67) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
