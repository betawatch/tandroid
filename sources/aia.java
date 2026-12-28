// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class aia {
    public final gia a;
    public final dt b;

    public aia(gia giaVar, dt dtVar) {
        this.a = giaVar;
        this.b = dtVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aia)) {
            return false;
        }
        aia aiaVar = (aia) obj;
        return this.a.equals(aiaVar.a) && this.b.equals(aiaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + (p84.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + p84.b + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
