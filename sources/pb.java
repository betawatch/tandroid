// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class pb implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dc b;

    public /* synthetic */ pb(dc dcVar, byte b) {
        this.a = b;
        this.b = dcVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        dc dcVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new pg2(dcVar, (l2d) obj, (byte) 22));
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
