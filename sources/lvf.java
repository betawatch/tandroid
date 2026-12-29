// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class lvf implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pvf b;

    public /* synthetic */ lvf(pvf pvfVar, byte b) {
        this.a = b;
        this.b = pvfVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        l7 l7Var;
        byte b = this.a;
        pvf pvfVar = this.b;
        switch (b) {
            case 0:
                pvfVar.n0((String) obj);
                break;
            default:
                k2d k2dVar = (k2d) obj;
                if (!pvfVar.isFinished && (l7Var = pvfVar.R) != null) {
                    if (k2dVar != null) {
                        nm.x1(l7Var);
                        pvfVar.u0(k2dVar, null);
                        break;
                    } else {
                        nm.h3(new mvf(pvfVar, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }
}
