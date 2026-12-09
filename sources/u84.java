// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class u84 implements ud6, g57 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ u84(int i, do8 do8Var, do8 do8Var2) {
        this.a = i;
        this.b = do8Var;
        this.c = do8Var2;
    }

    @Override // g57
    public final void a(p27 p27Var, int i) {
        ((k57) this.b).S(p27Var, i, this.a, (h57) this.c);
    }

    @Override // ud6
    public final void invoke(Object obj) {
        do8 do8Var = (do8) this.b;
        do8 do8Var2 = (do8) this.c;
        co8 co8Var = (co8) obj;
        byte b = this.a;
        co8Var.i(b);
        co8Var.A(b, do8Var, do8Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ u84(k57 k57Var, int i, h57 h57Var) {
        this.b = k57Var;
        this.a = i;
        this.c = h57Var;
    }
}
