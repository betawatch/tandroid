// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class kof implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ lq8 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ kof(lq8 lq8Var, int i, long j) {
        this.b = lq8Var;
        this.d = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        lq8 lq8Var = this.b;
        switch (b) {
            case 0:
                mof mofVar = (mof) lq8Var.c;
                String str = ojf.a;
                p93 p93Var = ((g64) mofVar).a.s;
                cl R = p93Var.R((c17) p93Var.d.e);
                p93Var.V(R, 1018, new l93(R, i, j));
                break;
            default:
                mof mofVar2 = (mof) lq8Var.c;
                String str2 = ojf.a;
                p93 p93Var2 = ((g64) mofVar2).a.s;
                cl R2 = p93Var2.R((c17) p93Var2.d.e);
                p93Var2.V(R2, 1021, new l93(R2, j, i));
                break;
        }
    }

    public /* synthetic */ kof(lq8 lq8Var, long j, int i) {
        this.b = lq8Var;
        this.c = j;
        this.d = i;
    }
}
