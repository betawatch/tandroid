// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class akb {
    public final int a;
    public final long b;
    public final Uri c;
    public final uz5 d;
    public final uz5 e;

    public akb(int i, long j, Uri uri, hp9 hp9Var, hp9 hp9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = uz5.q(hp9Var);
        this.e = uz5.q(hp9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof akb)) {
            return false;
        }
        akb akbVar = (akb) obj;
        return this.a == akbVar.a && this.b == akbVar.b && Objects.equals(this.c, akbVar.c) && Objects.equals(this.d, akbVar.d) && Objects.equals(this.e, akbVar.e);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
