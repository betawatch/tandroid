// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class uja {
    public final aka a;
    public final dt b;

    public uja(aka akaVar, dt dtVar) {
        this.a = akaVar;
        this.b = dtVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uja)) {
            return false;
        }
        uja ujaVar = (uja) obj;
        return this.a.equals(ujaVar.a) && this.b.equals(ujaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + (q84.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + q84.b + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
