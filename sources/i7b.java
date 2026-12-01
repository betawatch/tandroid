// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class i7b {
    public final int a;
    public final long b;
    public final Uri c;
    public final pr5 d;
    public final pr5 e;

    public i7b(int i, long j, Uri uri, ce9 ce9Var, ce9 ce9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = pr5.q(ce9Var);
        this.e = pr5.q(ce9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i7b)) {
            return false;
        }
        i7b i7bVar = (i7b) obj;
        return this.a == i7bVar.a && this.b == i7bVar.b && Objects.equals(this.c, i7bVar.c) && Objects.equals(this.d, i7bVar.d) && Objects.equals(this.e, i7bVar.e);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
