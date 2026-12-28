// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class j88 implements uy2 {
    public final /* synthetic */ wo1 a;

    public j88(wo1 wo1Var) {
        this.a = wo1Var;
    }

    @Override // uy2
    public final hz2 getContext() {
        return z54.a;
    }

    @Override // uy2
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof im9;
        wo1 wo1Var = this.a;
        if (z) {
            wo1Var.a(null, ((im9) obj).a);
        } else {
            wo1Var.a(obj, null);
        }
    }
}
