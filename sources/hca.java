// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class hca {
    public final nca a;
    public final sr b;

    public hca(nca ncaVar, sr srVar) {
        this.a = ncaVar;
        this.b = srVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hca)) {
            return false;
        }
        hca hcaVar = (hca) obj;
        return this.a.equals(hcaVar.a) && this.b.equals(hcaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + (s54.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + s54.b + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
