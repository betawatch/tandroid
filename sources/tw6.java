// default package

import android.net.Uri;
import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class tw6 {
    public static final tw6 d = new tw6(new oh2((byte) 29, false));
    public static final String e;
    public static final String f;
    public static final String g;
    public final Uri a;
    public final String b;
    public final Bundle c;

    static {
        String str = pjf.a;
        e = "0";
        f = "1";
        g = "2";
    }

    public tw6(oh2 oh2Var) {
        this.a = (Uri) oh2Var.b;
        this.b = (String) oh2Var.c;
        this.c = (Bundle) oh2Var.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tw6)) {
            return false;
        }
        tw6 tw6Var = (tw6) obj;
        if (Objects.equals(this.a, tw6Var.a) && Objects.equals(this.b, tw6Var.b)) {
            if ((this.c == null) == (tw6Var.c == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Uri uri = this.a;
        int hashCode = (uri == null ? 0 : uri.hashCode()) * 31;
        String str = this.b;
        return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.c != null ? 1 : 0);
    }
}
