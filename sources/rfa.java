// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class rfa {
    public final ufa a;
    public final ufa b;

    public rfa(ufa ufaVar, ufa ufaVar2) {
        this.a = ufaVar;
        this.b = ufaVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rfa.class != obj.getClass()) {
            return false;
        }
        rfa rfaVar = (rfa) obj;
        return this.a.equals(rfaVar.a) && this.b.equals(rfaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        ufa ufaVar = this.a;
        sb.append(ufaVar);
        ufa ufaVar2 = this.b;
        if (ufaVar.equals(ufaVar2)) {
            str = "";
        } else {
            str = ", " + ufaVar2;
        }
        return y40.k(sb, str, "]");
    }
}
