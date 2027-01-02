// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;
    public final /* synthetic */ w8d c;

    public /* synthetic */ lo1(ku1 ku1Var, w8d w8dVar, byte b) {
        this.a = b;
        this.b = ku1Var;
        this.c = w8dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w8d w8dVar = this.c;
        ku1 ku1Var = this.b;
        switch (b) {
            case 0:
                ku1Var.presentFragment(ku1.ra(w8dVar.id));
                break;
            default:
                ku1Var.Na(w8dVar);
                break;
        }
    }
}
