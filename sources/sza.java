// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uza b;

    public /* synthetic */ sza(uza uzaVar, byte b) {
        this.a = b;
        this.b = uzaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uza uzaVar = this.b;
        switch (b) {
            case 0:
                uzaVar.b();
                break;
            case 1:
                uzaVar.a();
                break;
            default:
                w21 w21Var = uzaVar.d;
                wza wzaVar = uzaVar.q;
                sza szaVar = uzaVar.p;
                y57 y57Var = uzaVar.b;
                if (!uzaVar.l) {
                    uzaVar.l = true;
                    y57Var.f((int) uzaVar.k, uzaVar.c(), true);
                    long j = wzaVar.g;
                    int i = wzaVar.a;
                    wzaVar.g = j + uzaVar.k;
                    ep7.f(i).k(ep7.A3, new Object[0]);
                    uzaVar.k = 0L;
                    ep7.f(i).k(ep7.o1, Long.valueOf(y57.B0(y57Var.k)), Integer.valueOf(y57Var.e1()), y57Var.k.reactions);
                }
                if (!uzaVar.m) {
                    uzaVar.m = true;
                    uzaVar.f.b = 5000L;
                    gl.r(szaVar);
                    gl.e3(szaVar, 5000L);
                    w21Var.k(true);
                    w21Var.w = szaVar;
                }
                uzaVar.e.b.setText(uzaVar.d());
                break;
        }
    }
}
