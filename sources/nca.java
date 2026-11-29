// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class nca {
    public final tca a;
    public final ss b;

    public nca(tca tcaVar, ss ssVar) {
        this.a = tcaVar;
        this.b = ssVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nca)) {
            return false;
        }
        nca ncaVar = (nca) obj;
        return this.a.equals(ncaVar.a) && this.b.equals(ncaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + (n64.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + n64.b + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
