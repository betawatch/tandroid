// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class av9 extends i86 {
    public final j86 e;

    public av9(j86 j86Var) {
        this.e = j86Var;
    }

    @Override // i86
    public final boolean k() {
        return false;
    }

    @Override // i86
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof pu2;
        j86 j86Var = this.e;
        if (z) {
            j86Var.resumeWith(blf.a(((pu2) v).a));
        } else {
            j86Var.resumeWith(w1e.a(v));
        }
    }
}
