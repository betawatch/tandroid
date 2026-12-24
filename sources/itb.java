// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class itb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rtb b;

    public /* synthetic */ itb(rtb rtbVar, byte b) {
        this.a = b;
        this.b = rtbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rtb rtbVar = this.b;
        switch (b) {
            case 0:
                rtbVar.b0 = false;
                break;
            case 1:
                wtb wtbVar = rtbVar.d0;
                w51.h(wtbVar.c);
                super/*i01*/.dismiss();
                break;
            case 2:
                rtbVar.w.setLoading(false);
                wtb wtbVar2 = rtbVar.d0;
                wtbVar2.B0();
                wtbVar2.k1.E(0);
                break;
            case 3:
                wtb wtbVar3 = rtbVar.d0;
                wtbVar3.F1 = 6;
                wtbVar3.k1.E(1);
                break;
            case 4:
                rtbVar.n.g(2);
                rtbVar.f.forceLayout();
                rtbVar.k();
                break;
            default:
                int i = rtbVar.a;
                wtb wtbVar4 = rtbVar.d0;
                if (i != 0) {
                    wtbVar4.onBackPressed();
                    break;
                } else {
                    wtbVar4.dismiss();
                    break;
                }
        }
    }
}
