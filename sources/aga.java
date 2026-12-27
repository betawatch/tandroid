// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class aga {
    public final dga a;
    public final dga b;

    public aga(dga dgaVar, dga dgaVar2) {
        this.a = dgaVar;
        this.b = dgaVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || aga.class != obj.getClass()) {
            return false;
        }
        aga agaVar = (aga) obj;
        return this.a.equals(agaVar.a) && this.b.equals(agaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        dga dgaVar = this.a;
        sb.append(dgaVar);
        dga dgaVar2 = this.b;
        if (dgaVar.equals(dgaVar2)) {
            str = "";
        } else {
            str = ", " + dgaVar2;
        }
        return w50.k(sb, str, "]");
    }
}
