// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class q84 implements pc6, c47 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ q84(int i, wm8 wm8Var, wm8 wm8Var2) {
        this.a = i;
        this.b = wm8Var;
        this.c = wm8Var2;
    }

    @Override // c47
    public final void a(l17 l17Var, int i) {
        ((g47) this.b).S(l17Var, i, this.a, (d47) this.c);
    }

    @Override // pc6
    public final void invoke(Object obj) {
        wm8 wm8Var = (wm8) this.b;
        wm8 wm8Var2 = (wm8) this.c;
        vm8 vm8Var = (vm8) obj;
        byte b = this.a;
        vm8Var.i(b);
        vm8Var.A(b, wm8Var, wm8Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ q84(g47 g47Var, int i, d47 d47Var) {
        this.b = g47Var;
        this.a = i;
        this.c = d47Var;
    }
}
