// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class oga {
    public final uga a;
    public final fs b;

    public oga(uga ugaVar, fs fsVar) {
        this.a = ugaVar;
        this.b = fsVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oga)) {
            return false;
        }
        oga ogaVar = (oga) obj;
        return this.a.equals(ogaVar.a) && this.b.equals(ogaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + (k74.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + k74.b + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
