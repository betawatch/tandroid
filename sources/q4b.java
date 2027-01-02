// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class q4b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j5b b;
    public final /* synthetic */ qg2 c;

    public /* synthetic */ q4b(j5b j5bVar, qg2 qg2Var, byte b) {
        this.a = b;
        this.b = j5bVar;
        this.c = qg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable;
        byte b = this.a;
        qg2 qg2Var = this.c;
        j5b j5bVar = this.b;
        switch (b) {
            case 0:
                if (!j5bVar.i) {
                    j5bVar.f = qg2Var;
                    j5bVar.a();
                    Runnable runnable2 = j5bVar.e;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            default:
                if (qg2Var != null) {
                    j5b.T = j5bVar.b;
                    j5b.U = qg2Var;
                }
                if (!j5bVar.i) {
                    j5bVar.f = qg2Var;
                    if (qg2Var != null && (runnable = j5bVar.e) != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
