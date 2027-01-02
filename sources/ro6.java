// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ro6 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public ro6(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != ro6.class) {
            return false;
        }
        ro6 ro6Var = (ro6) obj;
        return TextUtils.equals(this.a, ro6Var.a) && this.b == ro6Var.b && this.c == ro6Var.c;
    }

    public final int hashCode() {
        return ((sr2.k(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
