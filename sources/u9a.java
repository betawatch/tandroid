// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class u9a {
    public final x9a a;
    public final x9a b;

    public u9a(x9a x9aVar, x9a x9aVar2) {
        this.a = x9aVar;
        this.b = x9aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u9a.class != obj.getClass()) {
            return false;
        }
        u9a u9aVar = (u9a) obj;
        return this.a.equals(u9aVar.a) && this.b.equals(u9aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        x9a x9aVar = this.a;
        sb.append(x9aVar);
        x9a x9aVar2 = this.b;
        if (x9aVar.equals(x9aVar2)) {
            str = "";
        } else {
            str = ", " + x9aVar2;
        }
        return o40.l(sb, str, "]");
    }
}
