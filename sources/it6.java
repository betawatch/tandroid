// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class it6 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public it6(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != it6.class) {
            return false;
        }
        it6 it6Var = (it6) obj;
        return TextUtils.equals(this.a, it6Var.a) && this.b == it6Var.b && this.c == it6Var.c;
    }

    public final int hashCode() {
        return ((zu2.h(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
