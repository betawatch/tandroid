// default package

import android.net.Uri;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class jw6 {
    public static final String b;
    public final Uri a;

    static {
        String str = pjf.a;
        b = "0";
    }

    public jw6(lh3 lh3Var) {
        this.a = (Uri) lh3Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof jw6) && this.a.equals(((jw6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
