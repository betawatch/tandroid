// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class skb {
    public final int a;
    public final long b;
    public final Uri c;
    public final r06 d;
    public final r06 e;

    public skb(int i, long j, Uri uri, up9 up9Var, up9 up9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = r06.q(up9Var);
        this.e = r06.q(up9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof skb)) {
            return false;
        }
        skb skbVar = (skb) obj;
        return this.a == skbVar.a && this.b == skbVar.b && Objects.equals(this.c, skbVar.c) && Objects.equals(this.d, skbVar.d) && Objects.equals(this.e, skbVar.e);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
