// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class qhb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zhb b;

    public /* synthetic */ qhb(zhb zhbVar, byte b) {
        this.a = b;
        this.b = zhbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zhb zhbVar = this.b;
        switch (b) {
            case 0:
                zhbVar.V = false;
                break;
            case 1:
                eib eibVar = zhbVar.a0;
                e41.h(eibVar.c);
                super/*vy0*/.dismiss();
                break;
            case 2:
                zhbVar.w.setLoading(false);
                eib eibVar2 = zhbVar.a0;
                eibVar2.A0();
                eibVar2.h1.C(0);
                break;
            case 3:
                eib eibVar3 = zhbVar.a0;
                eibVar3.C1 = 6;
                eibVar3.h1.C(1);
                break;
            case 4:
                zhbVar.n.g(2);
                zhbVar.f.forceLayout();
                zhbVar.k();
                break;
            default:
                int i = zhbVar.a;
                eib eibVar4 = zhbVar.a0;
                if (i != 0) {
                    eibVar4.onBackPressed();
                    break;
                } else {
                    eibVar4.dismiss();
                    break;
                }
        }
    }
}
