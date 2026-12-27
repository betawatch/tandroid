// default package

import android.net.Uri;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class j57 {
    public static final String b;
    public final Uri a;

    static {
        String str = ufe.a;
        b = "0";
    }

    public j57(jc5 jc5Var) {
        this.a = (Uri) jc5Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof j57) && this.a.equals(((j57) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
