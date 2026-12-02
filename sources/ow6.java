// default package

import android.net.Uri;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ow6 {
    public static final String b;
    public final Uri a;

    static {
        String str = hic.a;
        b = "0";
    }

    public ow6(gj4 gj4Var) {
        this.a = (Uri) gj4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ow6) && this.a.equals(((ow6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
