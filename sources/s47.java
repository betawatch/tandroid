// default package

import android.net.Uri;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class s47 {
    public static final String b;
    public final Uri a;

    static {
        String str = ovc.a;
        b = "0";
    }

    public s47(hn4 hn4Var) {
        this.a = (Uri) hn4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof s47) && this.a.equals(((s47) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
