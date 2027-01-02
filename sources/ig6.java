// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig6 implements te {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj6 b;

    public /* synthetic */ ig6(pj6 pj6Var, byte b) {
        this.a = b;
        this.b = pj6Var;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        pj6 pj6Var = this.b;
        switch (b) {
            case 0:
                pj6Var.b[pj6Var.a].d();
                pj6Var.O1(true, true);
                break;
            default:
                pj6Var.r0 = true;
                if (pj6Var.a != 0) {
                    pj6Var.a2(0, true, null, true);
                    break;
                }
                break;
        }
    }
}
