// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
