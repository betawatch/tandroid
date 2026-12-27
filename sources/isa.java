// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class isa {
    public final osa a;
    public final rt b;

    public isa(osa osaVar, rt rtVar) {
        this.a = osaVar;
        this.b = rtVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof isa)) {
            return false;
        }
        isa isaVar = (isa) obj;
        return this.a.equals(isaVar.a) && this.b.equals(isaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + (ec4.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + ec4.b + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
