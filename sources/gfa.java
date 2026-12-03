// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class gfa {
    public final mfa a;
    public final es b;

    public gfa(mfa mfaVar, es esVar) {
        this.a = mfaVar;
        this.b = esVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gfa)) {
            return false;
        }
        gfa gfaVar = (gfa) obj;
        return this.a.equals(gfaVar.a) && this.b.equals(gfaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + (k74.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + k74.b + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
