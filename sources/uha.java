// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class uha {
    public final aia a;
    public final qs b;

    public uha(aia aiaVar, qs qsVar) {
        this.a = aiaVar;
        this.b = qsVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uha)) {
            return false;
        }
        uha uhaVar = (uha) obj;
        return this.a.equals(uhaVar.a) && this.b.equals(uhaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + (s74.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + s74.b + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
