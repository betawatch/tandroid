// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class jab {
    public final int a;
    public final long b;
    public final Uri c;
    public final dv5 d;
    public final dv5 e;

    public jab(int i, long j, Uri uri, oh9 oh9Var, oh9 oh9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = dv5.q(oh9Var);
        this.e = dv5.q(oh9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jab)) {
            return false;
        }
        jab jabVar = (jab) obj;
        return this.a == jabVar.a && this.b == jabVar.b && Objects.equals(this.c, jabVar.c) && Objects.equals(this.d, jabVar.d) && Objects.equals(this.e, jabVar.e);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
