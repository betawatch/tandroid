// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class rb4 {
    public boolean a = true;
    public byte b = 0;
    public String c = "Ad";
    public boolean d = true;

    public final boolean equals(Object obj) {
        if (!(obj instanceof rb4)) {
            return false;
        }
        rb4 rb4Var = (rb4) obj;
        return this.a == rb4Var.a && this.b == rb4Var.b && this.d == rb4Var.d && TextUtils.equals(this.c, rb4Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b * 7) + ((this.a ? 1 : 0) * 31) + (this.d ? 1 : 0) + 2;
    }
}
