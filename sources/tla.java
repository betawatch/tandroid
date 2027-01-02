// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class tla implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dsb b;
    public final /* synthetic */ int c;
    public final /* synthetic */ n57 d;
    public final /* synthetic */ nb2 e;
    public final /* synthetic */ jpd f;

    public /* synthetic */ tla(dsb dsbVar, int i, n57 n57Var, nb2 nb2Var, jpd jpdVar, byte b) {
        this.a = b;
        this.b = dsbVar;
        this.c = i;
        this.d = n57Var;
        this.e = nb2Var;
        this.f = jpdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jpd jpdVar = this.f;
        nb2 nb2Var = this.e;
        n57 n57Var = this.d;
        int i = this.c;
        dsb dsbVar = this.b;
        switch (b) {
            case 0:
                cr3.q(i).a(sc4.t(null, dsbVar), n57Var, nb2Var);
                sc4.I(i).a0(dsbVar, jpdVar, 1, 1);
                break;
            default:
                cr3.q(i).a(sc4.t(null, dsbVar), n57Var, nb2Var);
                sc4.I(i).a0(dsbVar, jpdVar, 1, 1);
                break;
        }
    }
}
