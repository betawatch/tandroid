// default package

import android.net.Uri;
import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class uy6 {
    public static final uy6 d = new uy6(new xo3((byte) 17, false));
    public static final String e;
    public static final String f;
    public static final String g;
    public final Uri a;
    public final String b;
    public final Bundle c;

    static {
        String str = wkc.a;
        e = "0";
        f = "1";
        g = "2";
    }

    public uy6(xo3 xo3Var) {
        this.a = (Uri) xo3Var.b;
        this.b = (String) xo3Var.c;
        this.c = (Bundle) xo3Var.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uy6)) {
            return false;
        }
        uy6 uy6Var = (uy6) obj;
        if (Objects.equals(this.a, uy6Var.a) && Objects.equals(this.b, uy6Var.b)) {
            if ((this.c == null) == (uy6Var.c == null)) {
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
