// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class k5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m5b b;

    public /* synthetic */ k5b(m5b m5bVar, byte b) {
        this.a = b;
        this.b = m5bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m5b m5bVar = this.b;
        switch (b) {
            case 0:
                m5bVar.b();
                break;
            case 1:
                m5bVar.a();
                break;
            default:
                n41 n41Var = m5bVar.d;
                o5b o5bVar = m5bVar.q;
                k5b k5bVar = m5bVar.p;
                xa7 xa7Var = m5bVar.b;
                if (!m5bVar.l) {
                    m5bVar.l = true;
                    xa7Var.f((int) m5bVar.k, m5bVar.c(), true);
                    long j = o5bVar.g;
                    int i = o5bVar.a;
                    o5bVar.g = j + m5bVar.k;
                    yv7.f(i).k(yv7.E3, new Object[0]);
                    m5bVar.k = 0L;
                    yv7.f(i).k(yv7.q1, Long.valueOf(xa7.E0(xa7Var.k)), Integer.valueOf(xa7Var.j1()), xa7Var.k.reactions);
                }
                if (!m5bVar.m) {
                    m5bVar.m = true;
                    m5bVar.f.b = 5000L;
                    nm.r(k5bVar);
                    nm.i3(k5bVar, 5000L);
                    n41Var.k(true);
                    n41Var.w = k5bVar;
                }
                m5bVar.e.b.setText(m5bVar.d());
                break;
        }
    }
}
