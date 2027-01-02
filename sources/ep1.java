// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ep1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ku1 b;
    public final /* synthetic */ efb c;
    public final /* synthetic */ bvb d;
    public final /* synthetic */ w8d e;

    public /* synthetic */ ep1(ku1 ku1Var, efb efbVar, bvb bvbVar, w8d w8dVar) {
        this.b = ku1Var;
        this.c = efbVar;
        this.d = bvbVar;
        this.e = w8dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w8d w8dVar = this.e;
        bvb bvbVar = this.d;
        efb efbVar = this.c;
        ku1 ku1Var = this.b;
        switch (b) {
            case 0:
                ku1Var.v9(efbVar, bvbVar, w8dVar);
                break;
            default:
                ku1Var.t9(efbVar, bvbVar, w8dVar);
                break;
        }
    }

    public /* synthetic */ ep1(ku1 ku1Var, bvb bvbVar, efb efbVar, w8d w8dVar) {
        this.b = ku1Var;
        this.d = bvbVar;
        this.c = efbVar;
        this.e = w8dVar;
    }
}
