// default package

import android.net.Uri;
import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class iy6 {
    public static final iy6 d = new iy6(new wo3((byte) 17, false));
    public static final String e;
    public static final String f;
    public static final String g;
    public final Uri a;
    public final String b;
    public final Bundle c;

    static {
        String str = nkc.a;
        e = "0";
        f = "1";
        g = "2";
    }

    public iy6(wo3 wo3Var) {
        this.a = (Uri) wo3Var.b;
        this.b = (String) wo3Var.c;
        this.c = (Bundle) wo3Var.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iy6)) {
            return false;
        }
        iy6 iy6Var = (iy6) obj;
        if (Objects.equals(this.a, iy6Var.a) && Objects.equals(this.b, iy6Var.b)) {
            if ((this.c == null) == (iy6Var.c == null)) {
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
