// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qra {
    public final wra a;
    public final tt b;

    public qra(wra wraVar, tt ttVar) {
        this.a = wraVar;
        this.b = ttVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qra)) {
            return false;
        }
        qra qraVar = (qra) obj;
        return this.a.equals(qraVar.a) && this.b.equals(qraVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + (jc4.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + jc4.b + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
