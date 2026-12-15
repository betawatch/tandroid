// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jjb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sjb b;

    public /* synthetic */ jjb(sjb sjbVar, byte b) {
        this.a = b;
        this.b = sjbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sjb sjbVar = this.b;
        switch (b) {
            case 0:
                sjbVar.V = false;
                break;
            case 1:
                yjb yjbVar = sjbVar.a0;
                e41.h(yjbVar.c);
                super/*vy0*/.dismiss();
                break;
            case 2:
                sjbVar.w.setLoading(false);
                yjb yjbVar2 = sjbVar.a0;
                yjbVar2.A0();
                yjbVar2.h1.E(0);
                break;
            case 3:
                yjb yjbVar3 = sjbVar.a0;
                yjbVar3.C1 = 6;
                yjbVar3.h1.E(1);
                break;
            case 4:
                sjbVar.n.g(2);
                sjbVar.f.forceLayout();
                sjbVar.k();
                break;
            default:
                int i = sjbVar.a;
                yjb yjbVar4 = sjbVar.a0;
                if (i != 0) {
                    yjbVar4.onBackPressed();
                    break;
                } else {
                    yjbVar4.dismiss();
                    break;
                }
        }
    }
}
