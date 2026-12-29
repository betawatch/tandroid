// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class f76 implements gd8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oea b;

    public /* synthetic */ f76(oea oeaVar, byte b) {
        this.a = b;
        this.b = oeaVar;
    }

    @Override // gd8
    public final void d(int i) {
        byte b = this.a;
        oea oeaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                if (i == 1) {
                    oeaVar.run();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    oeaVar.run();
                    break;
                }
                break;
        }
    }
}
