// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class r5a {
    public final u5a a;
    public final u5a b;

    public r5a(u5a u5aVar, u5a u5aVar2) {
        this.a = u5aVar;
        this.b = u5aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r5a.class != obj.getClass()) {
            return false;
        }
        r5a r5aVar = (r5a) obj;
        return this.a.equals(r5aVar.a) && this.b.equals(r5aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        u5a u5aVar = this.a;
        sb.append(u5aVar);
        u5a u5aVar2 = this.b;
        if (u5aVar.equals(u5aVar2)) {
            str = "";
        } else {
            str = ", " + u5aVar2;
        }
        return a10.k(sb, str, "]");
    }
}
