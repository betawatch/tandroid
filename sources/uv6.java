// default package

import android.net.Uri;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class uv6 {
    public static final String b;
    public final Uri a;

    static {
        String str = mhc.a;
        b = "0";
    }

    public uv6(li4 li4Var) {
        this.a = (Uri) li4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof uv6) && this.a.equals(((uv6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
