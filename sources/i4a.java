// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class i4a {
    public final l4a a;
    public final l4a b;

    public i4a(l4a l4aVar, l4a l4aVar2) {
        this.a = l4aVar;
        this.b = l4aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i4a.class != obj.getClass()) {
            return false;
        }
        i4a i4aVar = (i4a) obj;
        return this.a.equals(i4aVar.a) && this.b.equals(i4aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        l4a l4aVar = this.a;
        sb.append(l4aVar);
        l4a l4aVar2 = this.b;
        if (l4aVar.equals(l4aVar2)) {
            str = "";
        } else {
            str = ", " + l4aVar2;
        }
        return z00.k(sb, str, "]");
    }
}
