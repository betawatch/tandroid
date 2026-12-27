// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rlb {
    public final int a;
    public final long b;
    public final Uri c;
    public final t06 d;
    public final t06 e;

    public rlb(int i, long j, Uri uri, tq9 tq9Var, tq9 tq9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = t06.q(tq9Var);
        this.e = t06.q(tq9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rlb)) {
            return false;
        }
        rlb rlbVar = (rlb) obj;
        return this.a == rlbVar.a && this.b == rlbVar.b && Objects.equals(this.c, rlbVar.c) && Objects.equals(this.d, rlbVar.d) && Objects.equals(this.e, rlbVar.e);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
