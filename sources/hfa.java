// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class hfa {
    public final nfa a;
    public final es b;

    public hfa(nfa nfaVar, es esVar) {
        this.a = nfaVar;
        this.b = esVar;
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
        return this.b.hashCode() + ((this.a.hashCode() + (k74.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + k74.b + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
