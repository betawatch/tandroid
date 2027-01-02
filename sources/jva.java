// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class jva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lva b;

    public /* synthetic */ jva(lva lvaVar, byte b) {
        this.a = b;
        this.b = lvaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lva lvaVar = this.b;
        switch (b) {
            case 0:
                lvaVar.b();
                break;
            case 1:
                lvaVar.a();
                break;
            default:
                w31 w31Var = lvaVar.d;
                nva nvaVar = lvaVar.q;
                jva jvaVar = lvaVar.p;
                n57 n57Var = lvaVar.b;
                if (!lvaVar.l) {
                    lvaVar.l = true;
                    n57Var.f((int) lvaVar.k, lvaVar.c(), true);
                    long j = nvaVar.g;
                    int i = nvaVar.a;
                    nvaVar.g = j + lvaVar.k;
                    jq7.f(i).k(jq7.E3, new Object[0]);
                    lvaVar.k = 0L;
                    jq7.f(i).k(jq7.q1, Long.valueOf(n57.E0(n57Var.k)), Integer.valueOf(n57Var.j1()), n57Var.k.reactions);
                }
                if (!lvaVar.m) {
                    lvaVar.m = true;
                    lvaVar.f.b = 5000L;
                    pm.r(jvaVar);
                    pm.i3(jvaVar, 5000L);
                    w31Var.k(true);
                    w31Var.w = jvaVar;
                }
                lvaVar.e.b.setText(lvaVar.d());
                break;
        }
    }
}
