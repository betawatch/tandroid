// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class p6a {
    public final s6a a;
    public final s6a b;

    public p6a(s6a s6aVar, s6a s6aVar2) {
        this.a = s6aVar;
        this.b = s6aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p6a.class != obj.getClass()) {
            return false;
        }
        p6a p6aVar = (p6a) obj;
        return this.a.equals(p6aVar.a) && this.b.equals(p6aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        s6a s6aVar = this.a;
        sb.append(s6aVar);
        s6a s6aVar2 = this.b;
        if (s6aVar.equals(s6aVar2)) {
            str = "";
        } else {
            str = ", " + s6aVar2;
        }
        return j10.k(sb, str, "]");
    }
}
