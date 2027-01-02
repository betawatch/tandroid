// default package

import android.net.Uri;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bu6 {
    public static final String b;
    public final Uri a;

    static {
        String str = ojf.a;
        b = "0";
    }

    public bu6(se3 se3Var) {
        this.a = (Uri) se3Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof bu6) && this.a.equals(((bu6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
