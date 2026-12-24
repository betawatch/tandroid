// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ugb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wgb b;

    public /* synthetic */ ugb(wgb wgbVar, byte b) {
        this.a = b;
        this.b = wgbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wgb wgbVar = this.b;
        switch (b) {
            case 0:
                wgbVar.b();
                break;
            case 1:
                wgbVar.a();
                break;
            default:
                w51 w51Var = wgbVar.d;
                ygb ygbVar = wgbVar.q;
                ugb ugbVar = wgbVar.p;
                fi7 fi7Var = wgbVar.b;
                if (!wgbVar.l) {
                    wgbVar.l = true;
                    fi7Var.f((int) wgbVar.k, wgbVar.c(), true);
                    long j = ygbVar.g;
                    int i = ygbVar.a;
                    ygbVar.g = j + wgbVar.k;
                    j38.f(i).k(j38.E3, new Object[0]);
                    wgbVar.k = 0L;
                    j38.f(i).k(j38.q1, Long.valueOf(fi7.E0(fi7Var.k)), Integer.valueOf(fi7Var.i1()), fi7Var.k.reactions);
                }
                if (!wgbVar.m) {
                    wgbVar.m = true;
                    wgbVar.f.b = 5000L;
                    cn.r(ugbVar);
                    cn.h3(ugbVar, 5000L);
                    w51Var.k(true);
                    w51Var.w = ugbVar;
                }
                wgbVar.e.b.setText(wgbVar.d());
                break;
        }
    }
}
