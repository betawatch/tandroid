// default package

import android.net.Uri;
import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class dz6 {
    public static final dz6 d = new dz6(new jp3((byte) 17, false));
    public static final String e;
    public static final String f;
    public static final String g;
    public final Uri a;
    public final String b;
    public final Bundle c;

    static {
        String str = gmc.a;
        e = "0";
        f = "1";
        g = "2";
    }

    public dz6(jp3 jp3Var) {
        this.a = (Uri) jp3Var.b;
        this.b = (String) jp3Var.c;
        this.c = (Bundle) jp3Var.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dz6)) {
            return false;
        }
        dz6 dz6Var = (dz6) obj;
        if (Objects.equals(this.a, dz6Var.a) && Objects.equals(this.b, dz6Var.b)) {
            if ((this.c == null) == (dz6Var.c == null)) {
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
