// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
