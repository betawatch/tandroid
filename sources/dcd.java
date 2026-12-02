// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
