// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class g1c {
    public static final g1c e = new g1c(false, new d1c(TLObject.FLAG_31, -2147483647), j1c.a0, 0.0f);
    public final boolean a;
    public final d1c b;
    public final v0c c;
    public final float d;

    public g1c(boolean z, d1c d1cVar, v0c v0cVar, float f) {
        this.a = z;
        this.b = d1cVar;
        this.c = v0cVar;
        this.d = f;
    }

    public final v0c a(boolean z) {
        v0c v0cVar = j1c.a0;
        v0c v0cVar2 = this.c;
        return v0cVar2 != v0cVar ? v0cVar2 : this.d == 0.0f ? z ? j1c.b0 : j1c.c0 : j1c.d0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g1c.class != obj.getClass()) {
            return false;
        }
        g1c g1cVar = (g1c) obj;
        return this.c.equals(g1cVar.c) && this.b.equals(g1cVar.b);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
