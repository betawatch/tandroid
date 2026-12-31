// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class ecb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ncb b;

    public /* synthetic */ ecb(ncb ncbVar, byte b) {
        this.a = b;
        this.b = ncbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ncb ncbVar = this.b;
        switch (b) {
            case 0:
                ncbVar.b0 = false;
                break;
            case 1:
                tcb tcbVar = ncbVar.d0;
                c41.h(tcbVar.c);
                super/*sy0*/.dismiss();
                break;
            case 2:
                ncbVar.w.setLoading(false);
                tcb tcbVar2 = ncbVar.d0;
                tcbVar2.A0();
                tcbVar2.k1.C(0);
                break;
            case 3:
                tcb tcbVar3 = ncbVar.d0;
                tcbVar3.F1 = 6;
                tcbVar3.k1.C(1);
                break;
            case 4:
                ncbVar.n.g(2);
                ncbVar.f.forceLayout();
                ncbVar.k();
                break;
            default:
                int i = ncbVar.a;
                tcb tcbVar4 = ncbVar.d0;
                if (i != 0) {
                    tcbVar4.onBackPressed();
                    break;
                } else {
                    tcbVar4.dismiss();
                    break;
                }
        }
    }
}
