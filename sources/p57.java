// default package

import android.net.Uri;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class p57 {
    public static final String b;
    public final Uri a;

    static {
        String str = swc.a;
        b = "0";
    }

    public p57(jo4 jo4Var) {
        this.a = (Uri) jo4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof p57) && this.a.equals(((p57) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
