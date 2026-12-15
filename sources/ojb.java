// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ojb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xjb b;

    public /* synthetic */ ojb(xjb xjbVar, byte b) {
        this.a = b;
        this.b = xjbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xjb xjbVar = this.b;
        switch (b) {
            case 0:
                xjbVar.V = false;
                break;
            case 1:
                dkb dkbVar = xjbVar.a0;
                e41.h(dkbVar.c);
                super/*vy0*/.dismiss();
                break;
            case 2:
                xjbVar.w.setLoading(false);
                dkb dkbVar2 = xjbVar.a0;
                dkbVar2.A0();
                dkbVar2.h1.E(0);
                break;
            case 3:
                dkb dkbVar3 = xjbVar.a0;
                dkbVar3.C1 = 6;
                dkbVar3.h1.E(1);
                break;
            case 4:
                xjbVar.n.g(2);
                xjbVar.f.forceLayout();
                xjbVar.k();
                break;
            default:
                int i = xjbVar.a;
                dkb dkbVar4 = xjbVar.a0;
                if (i != 0) {
                    dkbVar4.onBackPressed();
                    break;
                } else {
                    dkbVar4.dismiss();
                    break;
                }
        }
    }
}
