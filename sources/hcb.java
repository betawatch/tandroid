// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class hcb {
    public final int a;
    public final long b;
    public final Uri c;
    public final bv5 d;
    public final bv5 e;

    public hcb(int i, long j, Uri uri, li9 li9Var, li9 li9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = bv5.q(li9Var);
        this.e = bv5.q(li9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hcb)) {
            return false;
        }
        hcb hcbVar = (hcb) obj;
        return this.a == hcbVar.a && this.b == hcbVar.b && Objects.equals(this.c, hcbVar.c) && Objects.equals(this.d, hcbVar.d) && Objects.equals(this.e, hcbVar.e);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
