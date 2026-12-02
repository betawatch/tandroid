// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class sea {
    public final yea a;
    public final rr b;

    public sea(yea yeaVar, rr rrVar) {
        this.a = yeaVar;
        this.b = rrVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sea)) {
            return false;
        }
        sea seaVar = (sea) obj;
        return this.a.equals(seaVar.a) && this.b.equals(seaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + (p64.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + p64.b + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
