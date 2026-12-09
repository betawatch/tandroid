// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class os6 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public os6(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != os6.class) {
            return false;
        }
        os6 os6Var = (os6) obj;
        return TextUtils.equals(this.a, os6Var.a) && this.b == os6Var.b && this.c == os6Var.c;
    }

    public final int hashCode() {
        return ((lu2.i(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
