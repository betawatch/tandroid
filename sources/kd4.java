// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class kd4 implements zk6, cc7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kd4(int i, yv8 yv8Var, yv8 yv8Var2) {
        this.a = i;
        this.b = yv8Var;
        this.c = yv8Var2;
    }

    @Override // cc7
    public final void a(l97 l97Var, int i) {
        ((gc7) this.b).S(l97Var, i, this.a, (dc7) this.c);
    }

    @Override // zk6
    public final void invoke(Object obj) {
        yv8 yv8Var = (yv8) this.b;
        yv8 yv8Var2 = (yv8) this.c;
        xv8 xv8Var = (xv8) obj;
        byte b = this.a;
        xv8Var.f(b);
        xv8Var.B(b, yv8Var, yv8Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kd4(gc7 gc7Var, int i, dc7 dc7Var) {
        this.b = gc7Var;
        this.a = i;
        this.c = dc7Var;
    }
}
