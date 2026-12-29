// default package

import android.net.Uri;
import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class q07 {
    public static final q07 d = new q07(new cl2((byte) 26, false));
    public static final String e;
    public static final String f;
    public static final String g;
    public final Uri a;
    public final String b;
    public final Bundle c;

    static {
        String str = lbf.a;
        e = "0";
        f = "1";
        g = "2";
    }

    public q07(cl2 cl2Var) {
        this.a = (Uri) cl2Var.b;
        this.b = (String) cl2Var.c;
        this.c = (Bundle) cl2Var.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q07)) {
            return false;
        }
        q07 q07Var = (q07) obj;
        if (Objects.equals(this.a, q07Var.a) && Objects.equals(this.b, q07Var.b)) {
            if ((this.c == null) == (q07Var.c == null)) {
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
