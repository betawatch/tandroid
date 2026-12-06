// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jh0 implements ih0 {
    public final /* synthetic */ hsa a;

    public jh0(hsa hsaVar) {
        this.a = hsaVar;
    }

    @Override // ih0
    public final void a(wu2 wu2Var) {
        boolean c = wu2Var.c();
        hsa hsaVar = this.a;
        if (c) {
            hsaVar.j(null, hsaVar.E);
            return;
        }
        he9 he9Var = hsaVar.u;
        if (he9Var != null) {
            ((k45) he9Var.b).onConnectionFailed(wu2Var);
        }
    }
}
