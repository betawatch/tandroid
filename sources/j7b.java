// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class j7b {
    public final int a;
    public final long b;
    public final Uri c;
    public final or5 d;
    public final or5 e;

    public j7b(int i, long j, Uri uri, de9 de9Var, de9 de9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = or5.q(de9Var);
        this.e = or5.q(de9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j7b)) {
            return false;
        }
        j7b j7bVar = (j7b) obj;
        return this.a == j7bVar.a && this.b == j7bVar.b && Objects.equals(this.c, j7bVar.c) && Objects.equals(this.d, j7bVar.d) && Objects.equals(this.e, j7bVar.e);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
