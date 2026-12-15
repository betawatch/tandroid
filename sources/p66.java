// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p66 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mda b;

    public /* synthetic */ p66(mda mdaVar, byte b) {
        this.a = b;
        this.b = mdaVar;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        mda mdaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.D1;
                if (mdaVar != null && "paid".equals(str)) {
                    mdaVar.run();
                    break;
                }
                break;
            default:
                if (mdaVar != null && "paid".equals(str)) {
                    mdaVar.run();
                    break;
                }
                break;
        }
    }
}
