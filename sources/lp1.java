// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lp1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ byte b;
    public final /* synthetic */ ku1 c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lp1(int i, ku1 ku1Var, boolean z) {
        this.b = i;
        this.c = ku1Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        ku1 ku1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                ku1Var.Bd(b2, z);
                break;
            default:
                if (b2 != 2) {
                    ku1Var.ua();
                    ku1Var.Vc();
                }
                noh.f(d41.b0(ku1Var), b2, z);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lp1(ku1 ku1Var, boolean z, int i) {
        this.c = ku1Var;
        this.d = z;
        this.b = i;
    }
}
