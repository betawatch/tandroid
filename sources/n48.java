// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class n48 implements wy2 {
    public final /* synthetic */ qo1 a;

    public n48(qo1 qo1Var) {
        this.a = qo1Var;
    }

    @Override // wy2
    public final jz2 getContext() {
        return x44.a;
    }

    @Override // wy2
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof qj9;
        qo1 qo1Var = this.a;
        if (z) {
            qo1Var.a(null, ((qj9) obj).a);
        } else {
            qo1Var.a(obj, null);
        }
    }
}
