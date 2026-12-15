// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class e88 implements qz2 {
    public final /* synthetic */ yo1 a;

    public e88(yo1 yo1Var) {
        this.a = yo1Var;
    }

    @Override // qz2
    public final d03 getContext() {
        return v54.a;
    }

    @Override // qz2
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof bn9;
        yo1 yo1Var = this.a;
        if (z) {
            yo1Var.a(null, ((bn9) obj).a);
        } else {
            yo1Var.a(obj, null);
        }
    }
}
