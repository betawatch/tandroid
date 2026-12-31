// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class c5b {
    public final int a;
    public final long b;
    public final Uri c;
    public final vr5 d;
    public final vr5 e;

    public c5b(int i, long j, Uri uri, wd9 wd9Var, wd9 wd9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = vr5.q(wd9Var);
        this.e = vr5.q(wd9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c5b)) {
            return false;
        }
        c5b c5bVar = (c5b) obj;
        return this.a == c5bVar.a && this.b == c5bVar.b && Objects.equals(this.c, c5bVar.c) && Objects.equals(this.d, c5bVar.d) && Objects.equals(this.e, c5bVar.e);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
