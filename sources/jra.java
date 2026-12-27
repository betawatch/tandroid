// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jra {
    public final pra a;
    public final rt b;

    public jra(pra praVar, rt rtVar) {
        this.a = praVar;
        this.b = rtVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jra)) {
            return false;
        }
        jra jraVar = (jra) obj;
        return this.a.equals(jraVar.a) && this.b.equals(jraVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + (dc4.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + dc4.b + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
