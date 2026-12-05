// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class m84 implements kc6, w37 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ m84(int i, pm8 pm8Var, pm8 pm8Var2) {
        this.a = i;
        this.b = pm8Var;
        this.c = pm8Var2;
    }

    @Override // w37
    public final void a(f17 f17Var, int i) {
        ((a47) this.b).S(f17Var, i, this.a, (x37) this.c);
    }

    @Override // kc6
    public final void invoke(Object obj) {
        pm8 pm8Var = (pm8) this.b;
        pm8 pm8Var2 = (pm8) this.c;
        om8 om8Var = (om8) obj;
        byte b = this.a;
        om8Var.h(b);
        om8Var.A(b, pm8Var, pm8Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ m84(a47 a47Var, int i, x37 x37Var) {
        this.b = a47Var;
        this.a = i;
        this.c = x37Var;
    }
}
