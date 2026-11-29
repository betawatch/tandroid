// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class t9d implements pe0 {
    public final /* synthetic */ f25 a;

    public t9d(f25 f25Var) {
        this.a = f25Var;
    }

    @Override // pe0
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        tb9 tb9Var = this.a.y;
        tb9Var.sendMessage(tb9Var.obtainMessage(1, valueOf));
    }
}
