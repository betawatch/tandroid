// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class aja {
    public final gja a;
    public final rs b;

    public aja(gja gjaVar, rs rsVar) {
        this.a = gjaVar;
        this.b = rsVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aja)) {
            return false;
        }
        aja ajaVar = (aja) obj;
        return this.a.equals(ajaVar.a) && this.b.equals(ajaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + (i84.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + i84.b + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
