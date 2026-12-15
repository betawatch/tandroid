// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class a88 implements qz2 {
    public final /* synthetic */ yo1 a;

    public a88(yo1 yo1Var) {
        this.a = yo1Var;
    }

    @Override // qz2
    public final d03 getContext() {
        return s54.a;
    }

    @Override // qz2
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof xm9;
        yo1 yo1Var = this.a;
        if (z) {
            yo1Var.a(null, ((xm9) obj).a);
        } else {
            yo1Var.a(obj, null);
        }
    }
}
