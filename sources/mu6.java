// default package

import android.net.Uri;
import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mu6 {
    public static final mu6 d = new mu6(new lu6((byte) 0, (boolean) (0 == true ? 1 : 0)));
    public static final String e;
    public static final String f;
    public static final String g;
    public final Uri a;
    public final String b;
    public final Bundle c;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        String str = ojf.a;
        e = "0";
        f = "1";
        g = "2";
    }

    public mu6(lu6 lu6Var) {
        this.a = (Uri) lu6Var.b;
        this.b = (String) lu6Var.c;
        this.c = (Bundle) lu6Var.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mu6)) {
            return false;
        }
        mu6 mu6Var = (mu6) obj;
        if (Objects.equals(this.a, mu6Var.a) && Objects.equals(this.b, mu6Var.b)) {
            if ((this.c == null) == (mu6Var.c == null)) {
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
