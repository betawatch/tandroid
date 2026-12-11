// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class t84 implements td6, u47 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ t84(int i, tn8 tn8Var, tn8 tn8Var2) {
        this.a = i;
        this.b = tn8Var;
        this.c = tn8Var2;
    }

    @Override // u47
    public final void a(d27 d27Var, int i) {
        ((y47) this.b).S(d27Var, i, this.a, (v47) this.c);
    }

    @Override // td6
    public final void invoke(Object obj) {
        tn8 tn8Var = (tn8) this.b;
        tn8 tn8Var2 = (tn8) this.c;
        sn8 sn8Var = (sn8) obj;
        byte b = this.a;
        sn8Var.i(b);
        sn8Var.A(b, tn8Var, tn8Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ t84(y47 y47Var, int i, v47 v47Var) {
        this.b = y47Var;
        this.a = i;
        this.c = v47Var;
    }
}
