// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class r1a {
    public final u1a a;
    public final u1a b;

    public r1a(u1a u1aVar, u1a u1aVar2) {
        this.a = u1aVar;
        this.b = u1aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r1a.class != obj.getClass()) {
            return false;
        }
        r1a r1aVar = (r1a) obj;
        return this.a.equals(r1aVar.a) && this.b.equals(r1aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        u1a u1aVar = this.a;
        sb.append(u1aVar);
        u1a u1aVar2 = this.b;
        if (u1aVar.equals(u1aVar2)) {
            str = "";
        } else {
            str = ", " + u1aVar2;
        }
        return b10.k(sb, str, "]");
    }
}
