// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ge4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ne4 b;
    public final /* synthetic */ me4 c;

    public /* synthetic */ ge4(ne4 ne4Var, me4 me4Var, byte b) {
        this.a = b;
        this.b = ne4Var;
        this.c = me4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        me4 me4Var = this.c;
        ne4 ne4Var = this.b;
        switch (b) {
            case 0:
                ne4Var.k(me4Var, null);
                me4Var.f.freeResources();
                break;
            default:
                me4Var.l = null;
                ne4Var.H0.remove(me4Var);
                me4Var.k = true;
                break;
        }
    }
}
