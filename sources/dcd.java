// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class dcd implements zd0 {
    public final /* synthetic */ c35 a;

    public dcd(c35 c35Var) {
        this.a = c35Var;
    }

    @Override // zd0
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        vd9 vd9Var = this.a.y;
        vd9Var.sendMessage(vd9Var.obtainMessage(1, valueOf));
    }
}
