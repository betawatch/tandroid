// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class kc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sc4 b;
    public final /* synthetic */ dsb c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ kc4(sc4 sc4Var, dsb dsbVar, boolean z, byte b) {
        this.a = b;
        this.b = sc4Var;
        this.c = dsbVar;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        dsb dsbVar = this.c;
        sc4 sc4Var = this.b;
        switch (b) {
            case 0:
                sc4Var.g0(dsbVar, z);
                break;
            default:
                sc4Var.d0(dsbVar, z);
                break;
        }
    }
}
