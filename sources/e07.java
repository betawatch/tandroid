// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class e07 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public e07(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != e07.class) {
            return false;
        }
        e07 e07Var = (e07) obj;
        return TextUtils.equals(this.a, e07Var.a) && this.b == e07Var.b && this.c == e07Var.c;
    }

    public final int hashCode() {
        return ((yw2.k(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
