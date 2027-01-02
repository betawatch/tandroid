// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class mqa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bta b;
    public final /* synthetic */ uy4 c;

    public /* synthetic */ mqa(bta btaVar, uy4 uy4Var, byte b) {
        this.a = b;
        this.b = btaVar;
        this.c = uy4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uy4 uy4Var = this.c;
        bta btaVar = this.b;
        switch (b) {
            case 0:
                if (uy4Var != null) {
                    uy4Var.dismiss();
                    btaVar.P0 = true;
                }
                btaVar.dismiss();
                break;
            default:
                if (uy4Var != null) {
                    uy4Var.dismiss();
                    btaVar.P0 = true;
                }
                btaVar.dismiss();
                break;
        }
    }
}
