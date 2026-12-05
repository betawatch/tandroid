// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class apd implements ph1 {
    public final rld a;

    public apd(rld rldVar) {
        this.a = rldVar;
    }

    @Override // ph1
    public final void a(ord ordVar) {
        n4f.i(ordVar, "channel must not be null");
    }

    @Override // ph1
    public final void b(ord ordVar) {
        n4f.i(ordVar, "channel must not be null");
    }

    @Override // ph1
    public final void c(ord ordVar) {
        n4f.i(ordVar, "channel must not be null");
    }

    @Override // ph1
    public final void d(ord ordVar) {
        n4f.i(ordVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && apd.class == obj.getClass() && this.a == ((apd) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
