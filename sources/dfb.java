// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class dfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nfb b;

    public /* synthetic */ dfb(nfb nfbVar, byte b) {
        this.a = b;
        this.b = nfbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nfb nfbVar = this.b;
        switch (b) {
            case 0:
                nfbVar.V = false;
                break;
            case 1:
                sfb sfbVar = nfbVar.a0;
                t31.h(sfbVar.c);
                super/*ky0*/.dismiss();
                break;
            case 2:
                nfbVar.w.setLoading(false);
                sfb sfbVar2 = nfbVar.a0;
                sfbVar2.A0();
                sfbVar2.h1.D(0);
                break;
            case 3:
                sfb sfbVar3 = nfbVar.a0;
                sfbVar3.C1 = 6;
                sfbVar3.h1.D(1);
                break;
            case 4:
                nfbVar.n.g(2);
                nfbVar.f.forceLayout();
                nfbVar.k();
                break;
            default:
                int i = nfbVar.a;
                sfb sfbVar4 = nfbVar.a0;
                if (i != 0) {
                    sfbVar4.onBackPressed();
                    break;
                } else {
                    sfbVar4.dismiss();
                    break;
                }
        }
    }
}
