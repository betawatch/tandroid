// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class kab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ndb b;
    public final /* synthetic */ j75 c;

    public /* synthetic */ kab(ndb ndbVar, j75 j75Var, byte b) {
        this.a = b;
        this.b = ndbVar;
        this.c = j75Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j75 j75Var = this.c;
        ndb ndbVar = this.b;
        switch (b) {
            case 0:
                if (j75Var != null) {
                    j75Var.dismiss();
                    ndbVar.P0 = true;
                }
                ndbVar.dismiss();
                break;
            default:
                if (j75Var != null) {
                    j75Var.dismiss();
                    ndbVar.P0 = true;
                }
                ndbVar.dismiss();
                break;
        }
    }
}
