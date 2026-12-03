// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class j4a {
    public final m4a a;
    public final m4a b;

    public j4a(m4a m4aVar, m4a m4aVar2) {
        this.a = m4aVar;
        this.b = m4aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j4a.class != obj.getClass()) {
            return false;
        }
        j4a j4aVar = (j4a) obj;
        return this.a.equals(j4aVar.a) && this.b.equals(j4aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        m4a m4aVar = this.a;
        sb.append(m4aVar);
        m4a m4aVar2 = this.b;
        if (m4aVar.equals(m4aVar2)) {
            str = "";
        } else {
            str = ", " + m4aVar2;
        }
        return a10.k(sb, str, "]");
    }
}
