// default package

import android.net.Uri;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ty6 {
    public static final String b;
    public final Uri a;

    static {
        String str = gmc.a;
        b = "0";
    }

    public ty6(vl4 vl4Var) {
        this.a = (Uri) vl4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ty6) && this.a.equals(((ty6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
