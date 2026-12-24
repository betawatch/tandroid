// default package

import android.net.Uri;
import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class o67 {
    public static final o67 d = new o67(new b73((byte) 22, false));
    public static final String e;
    public static final String f;
    public static final String g;
    public final Uri a;
    public final String b;
    public final Bundle c;

    static {
        String str = ayc.a;
        e = "0";
        f = "1";
        g = "2";
    }

    public o67(b73 b73Var) {
        this.a = (Uri) b73Var.b;
        this.b = (String) b73Var.c;
        this.c = (Bundle) b73Var.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o67)) {
            return false;
        }
        o67 o67Var = (o67) obj;
        if (Objects.equals(this.a, o67Var.a) && Objects.equals(this.b, o67Var.b)) {
            if ((this.c == null) == (o67Var.c == null)) {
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
