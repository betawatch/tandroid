// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class cja {
    public final ija a;
    public final rs b;

    public cja(ija ijaVar, rs rsVar) {
        this.a = ijaVar;
        this.b = rsVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cja)) {
            return false;
        }
        cja cjaVar = (cja) obj;
        return this.a.equals(cjaVar.a) && this.b.equals(cjaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + (i84.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + i84.b + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
