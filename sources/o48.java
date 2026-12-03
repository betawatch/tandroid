// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class o48 implements wy2 {
    public final /* synthetic */ qo1 a;

    public o48(qo1 qo1Var) {
        this.a = qo1Var;
    }

    @Override // wy2
    public final jz2 getContext() {
        return x44.a;
    }

    @Override // wy2
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof rj9;
        qo1 qo1Var = this.a;
        if (z) {
            qo1Var.a(null, ((rj9) obj).a);
        } else {
            qo1Var.a(obj, null);
        }
    }
}
