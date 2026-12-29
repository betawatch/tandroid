// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class d7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f7b b;

    public /* synthetic */ d7b(f7b f7bVar, byte b) {
        this.a = b;
        this.b = f7bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f7b f7bVar = this.b;
        switch (b) {
            case 0:
                f7bVar.b();
                break;
            case 1:
                f7bVar.a();
                break;
            default:
                o41 o41Var = f7bVar.d;
                h7b h7bVar = f7bVar.q;
                d7b d7bVar = f7bVar.p;
                dc7 dc7Var = f7bVar.b;
                if (!f7bVar.l) {
                    f7bVar.l = true;
                    dc7Var.f((int) f7bVar.k, f7bVar.c(), true);
                    long j = h7bVar.g;
                    int i = h7bVar.a;
                    h7bVar.g = j + f7bVar.k;
                    ex7.f(i).k(ex7.E3, new Object[0]);
                    f7bVar.k = 0L;
                    ex7.f(i).k(ex7.q1, Long.valueOf(dc7.E0(dc7Var.k)), Integer.valueOf(dc7Var.j1()), dc7Var.k.reactions);
                }
                if (!f7bVar.m) {
                    f7bVar.m = true;
                    f7bVar.f.b = 5000L;
                    nm.r(d7bVar);
                    nm.i3(d7bVar, 5000L);
                    o41Var.k(true);
                    o41Var.w = d7bVar;
                }
                f7bVar.e.b.setText(f7bVar.d());
                break;
        }
    }
}
