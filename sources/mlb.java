// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mlb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vlb b;

    public /* synthetic */ mlb(vlb vlbVar, byte b) {
        this.a = b;
        this.b = vlbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vlb vlbVar = this.b;
        switch (b) {
            case 0:
                vlbVar.V = false;
                break;
            case 1:
                bmb bmbVar = vlbVar.a0;
                b41.h(bmbVar.c);
                super/*ry0*/.dismiss();
                break;
            case 2:
                vlbVar.w.setLoading(false);
                bmb bmbVar2 = vlbVar.a0;
                bmbVar2.B0();
                bmbVar2.h1.E(0);
                break;
            case 3:
                bmb bmbVar3 = vlbVar.a0;
                bmbVar3.C1 = 6;
                bmbVar3.h1.E(1);
                break;
            case 4:
                vlbVar.n.g(2);
                vlbVar.f.forceLayout();
                vlbVar.k();
                break;
            default:
                int i = vlbVar.a;
                bmb bmbVar4 = vlbVar.a0;
                if (i != 0) {
                    bmbVar4.onBackPressed();
                    break;
                } else {
                    bmbVar4.dismiss();
                    break;
                }
        }
    }
}
