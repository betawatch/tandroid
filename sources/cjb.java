// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cjb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ljb b;

    public /* synthetic */ cjb(ljb ljbVar, byte b) {
        this.a = b;
        this.b = ljbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ljb ljbVar = this.b;
        switch (b) {
            case 0:
                ljbVar.V = false;
                break;
            case 1:
                rjb rjbVar = ljbVar.a0;
                e41.h(rjbVar.c);
                super/*vy0*/.dismiss();
                break;
            case 2:
                ljbVar.w.setLoading(false);
                rjb rjbVar2 = ljbVar.a0;
                rjbVar2.A0();
                rjbVar2.h1.E(0);
                break;
            case 3:
                rjb rjbVar3 = ljbVar.a0;
                rjbVar3.C1 = 6;
                rjbVar3.h1.E(1);
                break;
            case 4:
                ljbVar.n.g(2);
                ljbVar.f.forceLayout();
                ljbVar.k();
                break;
            default:
                int i = ljbVar.a;
                rjb rjbVar4 = ljbVar.a0;
                if (i != 0) {
                    rjbVar4.onBackPressed();
                    break;
                } else {
                    rjbVar4.dismiss();
                    break;
                }
        }
    }
}
