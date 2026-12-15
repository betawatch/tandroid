// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class d88 implements qz2 {
    public final /* synthetic */ yo1 a;

    public d88(yo1 yo1Var) {
        this.a = yo1Var;
    }

    @Override // qz2
    public final d03 getContext() {
        return u54.a;
    }

    @Override // qz2
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof an9;
        yo1 yo1Var = this.a;
        if (z) {
            yo1Var.a(null, ((an9) obj).a);
        } else {
            yo1Var.a(obj, null);
        }
    }
}
