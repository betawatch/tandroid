// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class q2a {
    public final t2a a;
    public final t2a b;

    public q2a(t2a t2aVar, t2a t2aVar2) {
        this.a = t2aVar;
        this.b = t2aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q2a.class != obj.getClass()) {
            return false;
        }
        q2a q2aVar = (q2a) obj;
        return this.a.equals(q2aVar.a) && this.b.equals(q2aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        t2a t2aVar = this.a;
        sb.append(t2aVar);
        t2a t2aVar2 = this.b;
        if (t2aVar.equals(t2aVar2)) {
            str = "";
        } else {
            str = ", " + t2aVar2;
        }
        return b00.k(sb, str, "]");
    }
}
