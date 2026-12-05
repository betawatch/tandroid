// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class dr6 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public dr6(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != dr6.class) {
            return false;
        }
        dr6 dr6Var = (dr6) obj;
        return TextUtils.equals(this.a, dr6Var.a) && this.b == dr6Var.b && this.c == dr6Var.c;
    }

    public final int hashCode() {
        return ((zt2.j(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
