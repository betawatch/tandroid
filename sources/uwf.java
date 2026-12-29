// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class uwf implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ wwf b;
    public final /* synthetic */ vwf c;
    public final /* synthetic */ kwf d;

    public /* synthetic */ uwf(wwf wwfVar, kwf kwfVar, vwf vwfVar) {
        this.b = wwfVar;
        this.d = kwfVar;
        this.c = vwfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kwf kwfVar = this.d;
        vwf vwfVar = this.c;
        wwf wwfVar = this.b;
        switch (b) {
            case 0:
                if (kwfVar == null) {
                    if (vwfVar.e == null) {
                        wwfVar.e(vwfVar);
                        break;
                    } else {
                        wwfVar.c(vwfVar);
                        break;
                    }
                } else {
                    wwfVar.a(vwfVar, kwfVar);
                    break;
                }
            default:
                wwfVar.a(vwfVar, kwfVar);
                break;
        }
    }

    public /* synthetic */ uwf(wwf wwfVar, vwf vwfVar, kwf kwfVar) {
        this.b = wwfVar;
        this.c = vwfVar;
        this.d = kwfVar;
    }
}
