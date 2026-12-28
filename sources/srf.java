// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class srf implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wrf b;

    public /* synthetic */ srf(wrf wrfVar, byte b) {
        this.a = b;
        this.b = wrfVar;
    }

    @Override // d8f
    public final void a(Object obj) {
        l7 l7Var;
        byte b = this.a;
        wrf wrfVar = this.b;
        switch (b) {
            case 0:
                wrfVar.n0((String) obj);
                break;
            default:
                qzc qzcVar = (qzc) obj;
                if (!wrfVar.isFinished && (l7Var = wrfVar.R) != null) {
                    if (qzcVar != null) {
                        nm.x1(l7Var);
                        wrfVar.u0(qzcVar, null);
                        break;
                    } else {
                        nm.h3(new trf(wrfVar, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }
}
