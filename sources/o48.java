// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class o48 implements xy2 {
    public final /* synthetic */ oo1 a;

    public o48(oo1 oo1Var) {
        this.a = oo1Var;
    }

    @Override // xy2
    public final kz2 getContext() {
        return y44.a;
    }

    @Override // xy2
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof rj9;
        oo1 oo1Var = this.a;
        if (z) {
            oo1Var.a(null, ((rj9) obj).a);
        } else {
            oo1Var.a(obj, null);
        }
    }
}
