// default package

import android.net.Uri;
import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class l07 {
    public static final l07 d = new l07(new ue3((byte) 18, false));
    public static final String e;
    public static final String f;
    public static final String g;
    public final Uri a;
    public final String b;
    public final Bundle c;

    static {
        String str = spc.a;
        e = "0";
        f = "1";
        g = "2";
    }

    public l07(ue3 ue3Var) {
        this.a = (Uri) ue3Var.b;
        this.b = (String) ue3Var.c;
        this.c = (Bundle) ue3Var.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l07)) {
            return false;
        }
        l07 l07Var = (l07) obj;
        if (Objects.equals(this.a, l07Var.a) && Objects.equals(this.b, l07Var.b)) {
            if ((this.c == null) == (l07Var.c == null)) {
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
