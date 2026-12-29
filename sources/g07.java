// default package

import android.net.Uri;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class g07 {
    public static final String b;
    public final Uri a;

    static {
        String str = lbf.a;
        b = "0";
    }

    public g07(zd3 zd3Var) {
        this.a = (Uri) zd3Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof g07) && this.a.equals(((g07) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
