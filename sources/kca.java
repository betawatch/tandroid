// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kca implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lda b;

    public /* synthetic */ kca(lda ldaVar, byte b) {
        this.a = b;
        this.b = ldaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lda ldaVar = this.b;
        switch (b) {
            case 0:
                ldaVar.u2 = true;
                br4 br4Var = ldaVar.s2;
                br4Var.r.setText("");
                pm.J3(br4Var.r);
                break;
            default:
                ph6 ph6Var = new ph6((byte) 26);
                if (!ldaVar.d) {
                    ph6Var.run();
                    break;
                } else {
                    br4 br4Var2 = ldaVar.s2;
                    if (br4Var2 != null) {
                        pm.x1(br4Var2.r);
                    }
                    pm.i3(ph6Var, 300L);
                    break;
                }
        }
    }
}
