// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kd1 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ njb b;

    public /* synthetic */ kd1(njb njbVar, byte b) {
        this.a = b;
        this.b = njbVar;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        njb njbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                njbVar.setPeriod(num.intValue());
                d8f d8fVar = njbVar.E1;
                if (d8fVar != null) {
                    d8fVar.a(num);
                    break;
                }
                break;
            default:
                d8f d8fVar2 = njbVar.F1;
                if (d8fVar2 != null) {
                    d8fVar2.a(num);
                    break;
                }
                break;
        }
    }
}
