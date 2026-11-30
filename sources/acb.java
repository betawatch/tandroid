// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class acb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jcb b;

    public /* synthetic */ acb(jcb jcbVar, byte b) {
        this.a = b;
        this.b = jcbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jcb jcbVar = this.b;
        switch (b) {
            case 0:
                jcbVar.V = false;
                break;
            case 1:
                ocb ocbVar = jcbVar.a0;
                w21.h(ocbVar.c);
                super/*nx0*/.dismiss();
                break;
            case 2:
                jcbVar.w.setLoading(false);
                ocb ocbVar2 = jcbVar.a0;
                ocbVar2.G0();
                ocbVar2.l1.F(0);
                break;
            case 3:
                ocb ocbVar3 = jcbVar.a0;
                ocbVar3.G1 = 6;
                ocbVar3.l1.F(1);
                break;
            case 4:
                jcbVar.n.g(2);
                jcbVar.f.forceLayout();
                jcbVar.k();
                break;
            default:
                int i = jcbVar.a;
                ocb ocbVar4 = jcbVar.a0;
                if (i != 0) {
                    ocbVar4.onBackPressed();
                    break;
                } else {
                    ocbVar4.dismiss();
                    break;
                }
        }
    }
}
