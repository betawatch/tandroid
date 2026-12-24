// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qsa {
    public final wsa a;
    public final tt b;

    public qsa(wsa wsaVar, tt ttVar) {
        this.a = wsaVar;
        this.b = ttVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qsa)) {
            return false;
        }
        qsa qsaVar = (qsa) obj;
        return this.a.equals(qsaVar.a) && this.b.equals(qsaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + (lc4.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + lc4.b + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
