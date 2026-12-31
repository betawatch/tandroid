// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class h0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j0b b;

    public /* synthetic */ h0b(j0b j0bVar, byte b) {
        this.a = b;
        this.b = j0bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j0b j0bVar = this.b;
        switch (b) {
            case 0:
                j0bVar.b();
                break;
            case 1:
                j0bVar.a();
                break;
            default:
                c41 c41Var = j0bVar.d;
                l0b l0bVar = j0bVar.q;
                h0b h0bVar = j0bVar.p;
                z77 z77Var = j0bVar.b;
                if (!j0bVar.l) {
                    j0bVar.l = true;
                    z77Var.f((int) j0bVar.k, j0bVar.c(), true);
                    long j = l0bVar.g;
                    int i = l0bVar.a;
                    l0bVar.g = j + j0bVar.k;
                    ws7.f(i).k(ws7.E3, new Object[0]);
                    j0bVar.k = 0L;
                    ws7.f(i).k(ws7.q1, Long.valueOf(z77.E0(z77Var.k)), Integer.valueOf(z77Var.j1()), z77Var.k.reactions);
                }
                if (!j0bVar.m) {
                    j0bVar.m = true;
                    j0bVar.f.b = 5000L;
                    pm.r(h0bVar);
                    pm.i3(h0bVar, 5000L);
                    c41Var.k(true);
                    c41Var.w = h0bVar;
                }
                j0bVar.e.b.setText(j0bVar.d());
                break;
        }
    }
}
