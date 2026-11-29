// default package

import android.net.Uri;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pu6 {
    public static final String b;
    public final Uri a;

    static {
        String str = ifc.a;
        b = "0";
    }

    public pu6(tk3 tk3Var) {
        this.a = (Uri) tk3Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof pu6) && this.a.equals(((pu6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
