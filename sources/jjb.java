// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                sjbVar.b0 = false;
                break;
            case 1:
                xjb xjbVar = sjbVar.d0;
                o41.h(xjbVar.c);
                super/*dz0*/.dismiss();
                break;
            case 2:
                sjbVar.w.setLoading(false);
                xjb xjbVar2 = sjbVar.d0;
                xjbVar2.B0();
                xjbVar2.k1.E(0);
                break;
            case 3:
                xjb xjbVar3 = sjbVar.d0;
                xjbVar3.F1 = 6;
                xjbVar3.k1.E(1);
                break;
            case 4:
                sjbVar.n.g(2);
                sjbVar.f.forceLayout();
                sjbVar.k();
                break;
            default:
                int i = sjbVar.a;
                xjb xjbVar4 = sjbVar.d0;
                if (i != 0) {
                    xjbVar4.onBackPressed();
                    break;
                } else {
                    xjbVar4.dismiss();
                    break;
                }
        }
    }
}
