// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pb implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dc b;

    public /* synthetic */ pb(dc dcVar, byte b) {
        this.a = b;
        this.b = dcVar;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        dc dcVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new og2(dcVar, (rzc) obj, (byte) 22));
                break;
            case 1:
                dcVar.e0.commission_permille = ((Integer) obj).intValue();
                dcVar.T0();
                break;
            default:
                dcVar.e0.duration_months = ((Integer) dcVar.g0.get(((Integer) obj).intValue())).intValue();
                dcVar.T0();
                break;
        }
    }
}
