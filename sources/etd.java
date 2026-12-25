// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class etd implements jg0 {
    public final /* synthetic */ ec5 a;

    public etd(ec5 ec5Var) {
        this.a = ec5Var;
    }

    @Override // jg0
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        rp9 rp9Var = this.a.y;
        rp9Var.sendMessage(rp9Var.obtainMessage(1, valueOf));
    }
}
