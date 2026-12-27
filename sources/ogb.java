// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ogb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qgb b;

    public /* synthetic */ ogb(qgb qgbVar, byte b) {
        this.a = b;
        this.b = qgbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qgb qgbVar = this.b;
        switch (b) {
            case 0:
                qgbVar.b();
                break;
            case 1:
                qgbVar.a();
                break;
            default:
                q51 q51Var = qgbVar.d;
                sgb sgbVar = qgbVar.q;
                ogb ogbVar = qgbVar.p;
                vh7 vh7Var = qgbVar.b;
                if (!qgbVar.l) {
                    qgbVar.l = true;
                    vh7Var.f((int) qgbVar.k, qgbVar.c(), true);
                    long j = sgbVar.g;
                    int i = sgbVar.a;
                    sgbVar.g = j + qgbVar.k;
                    e38.f(i).k(e38.E3, new Object[0]);
                    qgbVar.k = 0L;
                    e38.f(i).k(e38.q1, Long.valueOf(vh7.E0(vh7Var.k)), Integer.valueOf(vh7Var.i1()), vh7Var.k.reactions);
                }
                if (!qgbVar.m) {
                    qgbVar.m = true;
                    qgbVar.f.b = 5000L;
                    an.r(ogbVar);
                    an.i3(ogbVar, 5000L);
                    q51Var.k(true);
                    q51Var.w = ogbVar;
                }
                qgbVar.e.b.setText(qgbVar.d());
                break;
        }
    }
}
