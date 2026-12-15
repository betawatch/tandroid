// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class t7a {
    public final w7a a;
    public final w7a b;

    public t7a(w7a w7aVar, w7a w7aVar2) {
        this.a = w7aVar;
        this.b = w7aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t7a.class != obj.getClass()) {
            return false;
        }
        t7a t7aVar = (t7a) obj;
        return this.a.equals(t7aVar.a) && this.b.equals(t7aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        w7a w7aVar = this.a;
        sb.append(w7aVar);
        w7a w7aVar2 = this.b;
        if (w7aVar.equals(w7aVar2)) {
            str = "";
        } else {
            str = ", " + w7aVar2;
        }
        return o40.l(sb, str, "]");
    }
}
