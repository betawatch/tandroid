// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class mha {
    public final sha a;
    public final qs b;

    public mha(sha shaVar, qs qsVar) {
        this.a = shaVar;
        this.b = qsVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mha)) {
            return false;
        }
        mha mhaVar = (mha) obj;
        return this.a.equals(mhaVar.a) && this.b.equals(mhaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + (r74.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + r74.b + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
