// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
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
                e41 e41Var = m5bVar.d;
                o5b o5bVar = m5bVar.q;
                k5b k5bVar = m5bVar.p;
                ca7 ca7Var = m5bVar.b;
                if (!m5bVar.l) {
                    m5bVar.l = true;
                    ca7Var.f((int) m5bVar.k, m5bVar.c(), true);
                    long j = o5bVar.g;
                    int i = o5bVar.a;
                    o5bVar.g = j + m5bVar.k;
                    ru7.f(i).k(ru7.B3, new Object[0]);
                    m5bVar.k = 0L;
                    ru7.f(i).k(ru7.q1, Long.valueOf(ca7.B0(ca7Var.k)), Integer.valueOf(ca7Var.f1()), ca7Var.k.reactions);
                }
                if (!m5bVar.m) {
                    m5bVar.m = true;
                    m5bVar.f.b = 5000L;
                    am.r(k5bVar);
                    am.g3(k5bVar, 5000L);
                    e41Var.k(true);
                    e41Var.w = k5bVar;
                }
                m5bVar.e.b.setText(m5bVar.d());
                break;
        }
    }
}
