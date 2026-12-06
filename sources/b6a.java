// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class b6a {
    public final e6a a;
    public final e6a b;

    public b6a(e6a e6aVar, e6a e6aVar2) {
        this.a = e6aVar;
        this.b = e6aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b6a.class != obj.getClass()) {
            return false;
        }
        b6a b6aVar = (b6a) obj;
        return this.a.equals(b6aVar.a) && this.b.equals(b6aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        e6a e6aVar = this.a;
        sb.append(e6aVar);
        e6a e6aVar2 = this.b;
        if (e6aVar.equals(e6aVar2)) {
            str = "";
        } else {
            str = ", " + e6aVar2;
        }
        return f10.k(sb, str, "]");
    }
}
