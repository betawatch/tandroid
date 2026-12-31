// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mda {
    public final sda a;
    public final ft b;

    public mda(sda sdaVar, ft ftVar) {
        this.a = sdaVar;
        this.b = ftVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mda)) {
            return false;
        }
        mda mdaVar = (mda) obj;
        return this.a.equals(mdaVar.a) && this.b.equals(mdaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + (p64.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + p64.b + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
