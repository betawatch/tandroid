// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jr6 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public jr6(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != jr6.class) {
            return false;
        }
        jr6 jr6Var = (jr6) obj;
        return TextUtils.equals(this.a, jr6Var.a) && this.b == jr6Var.b && this.c == jr6Var.c;
    }

    public final int hashCode() {
        return ((gu2.i(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
