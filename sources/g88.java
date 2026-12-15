// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class g88 implements qz2 {
    public final /* synthetic */ yo1 a;

    public g88(yo1 yo1Var) {
        this.a = yo1Var;
    }

    @Override // qz2
    public final d03 getContext() {
        return v54.a;
    }

    @Override // qz2
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof dn9;
        yo1 yo1Var = this.a;
        if (z) {
            yo1Var.a(null, ((dn9) obj).a);
        } else {
            yo1Var.a(obj, null);
        }
    }
}
