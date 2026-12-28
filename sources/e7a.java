// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class e7a {
    public final h7a a;
    public final h7a b;

    public e7a(h7a h7aVar, h7a h7aVar2) {
        this.a = h7aVar;
        this.b = h7aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e7a.class != obj.getClass()) {
            return false;
        }
        e7a e7aVar = (e7a) obj;
        return this.a.equals(e7aVar.a) && this.b.equals(e7aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        h7a h7aVar = this.a;
        sb.append(h7aVar);
        h7a h7aVar2 = this.b;
        if (h7aVar.equals(h7aVar2)) {
            str = "";
        } else {
            str = ", " + h7aVar2;
        }
        return h50.k(sb, str, "]");
    }
}
