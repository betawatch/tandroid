// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class dh4 {
    public boolean a = true;
    public byte b = 0;
    public String c = "Ad";
    public boolean d = true;

    public final boolean equals(Object obj) {
        if (!(obj instanceof dh4)) {
            return false;
        }
        dh4 dh4Var = (dh4) obj;
        return this.a == dh4Var.a && this.b == dh4Var.b && this.d == dh4Var.d && TextUtils.equals(this.c, dh4Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b * 7) + ((this.a ? 1 : 0) * 31) + (this.d ? 1 : 0) + 2;
    }
}
