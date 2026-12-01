// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
