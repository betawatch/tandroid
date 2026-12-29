// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ba8 implements wy2 {
    public final /* synthetic */ ap1 a;

    public ba8(ap1 ap1Var) {
        this.a = ap1Var;
    }

    @Override // wy2
    public final jz2 getContext() {
        return a64.a;
    }

    @Override // wy2
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof bo9;
        ap1 ap1Var = this.a;
        if (z) {
            ap1Var.a(null, ((bo9) obj).a);
        } else {
            ap1Var.a(obj, null);
        }
    }
}
