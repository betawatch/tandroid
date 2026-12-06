// default package

import android.net.Uri;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fx6 {
    public static final String b;
    public final Uri a;

    static {
        String str = dkc.a;
        b = "0";
    }

    public fx6(xu4 xu4Var) {
        this.a = (Uri) xu4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof fx6) && this.a.equals(((fx6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
