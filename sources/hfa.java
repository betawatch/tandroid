// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class hfa {
    public final nfa a;
    public final fs b;

    public hfa(nfa nfaVar, fs fsVar) {
        this.a = nfaVar;
        this.b = fsVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hfa)) {
            return false;
        }
        hfa hfaVar = (hfa) obj;
        return this.a.equals(hfaVar.a) && this.b.equals(hfaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + (l74.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + l74.b + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
