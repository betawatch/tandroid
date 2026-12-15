// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class nhd implements ye0 {
    public final /* synthetic */ l65 a;

    public nhd(l65 l65Var) {
        this.a = l65Var;
    }

    @Override // ye0
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        di9 di9Var = this.a.y;
        di9Var.sendMessage(di9Var.obtainMessage(1, valueOf));
    }
}
