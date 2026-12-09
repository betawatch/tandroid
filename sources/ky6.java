// default package

import android.net.Uri;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ky6 {
    public static final String b;
    public final Uri a;

    static {
        String str = wkc.a;
        b = "0";
    }

    public ky6(so4 so4Var) {
        this.a = (Uri) so4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ky6) && this.a.equals(((ky6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
