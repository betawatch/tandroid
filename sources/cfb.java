// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mfb b;

    public /* synthetic */ cfb(mfb mfbVar, byte b) {
        this.a = b;
        this.b = mfbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mfb mfbVar = this.b;
        switch (b) {
            case 0:
                mfbVar.V = false;
                break;
            case 1:
                rfb rfbVar = mfbVar.a0;
                t31.h(rfbVar.c);
                super/*ky0*/.dismiss();
                break;
            case 2:
                mfbVar.w.setLoading(false);
                rfb rfbVar2 = mfbVar.a0;
                rfbVar2.A0();
                rfbVar2.h1.D(0);
                break;
            case 3:
                rfb rfbVar3 = mfbVar.a0;
                rfbVar3.C1 = 6;
                rfbVar3.h1.D(1);
                break;
            case 4:
                mfbVar.n.g(2);
                mfbVar.f.forceLayout();
                mfbVar.k();
                break;
            default:
                int i = mfbVar.a;
                rfb rfbVar4 = mfbVar.a0;
                if (i != 0) {
                    rfbVar4.onBackPressed();
                    break;
                } else {
                    rfbVar4.dismiss();
                    break;
                }
        }
    }
}
