// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class d5b {
    public final int a;
    public final long b;
    public final Uri c;
    public final kq5 d;
    public final kq5 e;

    public d5b(int i, long j, Uri uri, bc9 bc9Var, bc9 bc9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = kq5.q(bc9Var);
        this.e = kq5.q(bc9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d5b)) {
            return false;
        }
        d5b d5bVar = (d5b) obj;
        return this.a == d5bVar.a && this.b == d5bVar.b && Objects.equals(this.c, d5bVar.c) && Objects.equals(this.d, d5bVar.d) && Objects.equals(this.e, d5bVar.e);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
