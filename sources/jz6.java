// default package

import android.net.Uri;
import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class jz6 {
    public static final jz6 d = new jz6(new lp3((byte) 17, false));
    public static final String e;
    public static final String f;
    public static final String g;
    public final Uri a;
    public final String b;
    public final Bundle c;

    static {
        String str = smc.a;
        e = "0";
        f = "1";
        g = "2";
    }

    public jz6(lp3 lp3Var) {
        this.a = (Uri) lp3Var.b;
        this.b = (String) lp3Var.c;
        this.c = (Bundle) lp3Var.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jz6)) {
            return false;
        }
        jz6 jz6Var = (jz6) obj;
        if (Objects.equals(this.a, jz6Var.a) && Objects.equals(this.b, jz6Var.b)) {
            if ((this.c == null) == (jz6Var.c == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Uri uri = this.a;
        int hashCode = (uri == null ? 0 : uri.hashCode()) * 31;
        String str = this.b;
        return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.c != null ? 1 : 0);
    }
}
