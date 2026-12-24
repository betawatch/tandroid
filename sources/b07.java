// default package

import android.net.Uri;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class b07 {
    public static final String b;
    public final Uri a;

    static {
        String str = spc.a;
        b = "0";
    }

    public b07(gm3 gm3Var) {
        this.a = (Uri) gm3Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof b07) && this.a.equals(((b07) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
