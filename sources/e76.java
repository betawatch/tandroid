// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class e76 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oea b;

    public /* synthetic */ e76(oea oeaVar, byte b) {
        this.a = b;
        this.b = oeaVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        oea oeaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.I1;
                if (oeaVar != null && "paid".equals(str)) {
                    oeaVar.run();
                    break;
                }
                break;
            default:
                if (oeaVar != null && "paid".equals(str)) {
                    oeaVar.run();
                    break;
                }
                break;
        }
    }
}
