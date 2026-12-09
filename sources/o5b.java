// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q5b b;

    public /* synthetic */ o5b(q5b q5bVar, byte b) {
        this.a = b;
        this.b = q5bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q5b q5bVar = this.b;
        switch (b) {
            case 0:
                q5bVar.b();
                break;
            case 1:
                q5bVar.a();
                break;
            default:
                e41 e41Var = q5bVar.d;
                s5b s5bVar = q5bVar.q;
                o5b o5bVar = q5bVar.p;
                pa7 pa7Var = q5bVar.b;
                if (!q5bVar.l) {
                    q5bVar.l = true;
                    pa7Var.f((int) q5bVar.k, q5bVar.c(), true);
                    long j = s5bVar.g;
                    int i = s5bVar.a;
                    s5bVar.g = j + q5bVar.k;
                    dv7.f(i).k(dv7.B3, new Object[0]);
                    q5bVar.k = 0L;
                    dv7.f(i).k(dv7.q1, Long.valueOf(pa7.B0(pa7Var.k)), Integer.valueOf(pa7Var.f1()), pa7Var.k.reactions);
                }
                if (!q5bVar.m) {
                    q5bVar.m = true;
                    q5bVar.f.b = 5000L;
                    bm.r(o5bVar);
                    bm.g3(o5bVar, 5000L);
                    e41Var.k(true);
                    e41Var.w = o5bVar;
                }
                q5bVar.e.b.setText(q5bVar.d());
                break;
        }
    }
}
