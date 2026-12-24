// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class jg8 implements x13 {
    public final /* synthetic */ nq1 a;

    public jg8(nq1 nq1Var) {
        this.a = nq1Var;
    }

    @Override // x13
    public final k23 getContext() {
        return v94.a;
    }

    @Override // x13
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof tv9;
        nq1 nq1Var = this.a;
        if (z) {
            nq1Var.a(null, ((tv9) obj).a);
        } else {
            nq1Var.a(obj, null);
        }
    }
}
