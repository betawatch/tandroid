// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class nda {
    public final tda a;
    public final sr b;

    public nda(tda tdaVar, sr srVar) {
        this.a = tdaVar;
        this.b = srVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nda)) {
            return false;
        }
        nda ndaVar = (nda) obj;
        return this.a.equals(ndaVar.a) && this.b.equals(ndaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + (u54.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + u54.b + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
