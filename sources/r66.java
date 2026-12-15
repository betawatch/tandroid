// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r66 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pda b;

    public /* synthetic */ r66(pda pdaVar, byte b) {
        this.a = b;
        this.b = pdaVar;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        pda pdaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.D1;
                if (pdaVar != null && "paid".equals(str)) {
                    pdaVar.run();
                    break;
                }
                break;
            default:
                if (pdaVar != null && "paid".equals(str)) {
                    pdaVar.run();
                    break;
                }
                break;
        }
    }
}
