// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u66 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sda b;

    public /* synthetic */ u66(sda sdaVar, byte b) {
        this.a = b;
        this.b = sdaVar;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        sda sdaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.D1;
                if (sdaVar != null && "paid".equals(str)) {
                    sdaVar.run();
                    break;
                }
                break;
            default:
                if (sdaVar != null && "paid".equals(str)) {
                    sdaVar.run();
                    break;
                }
                break;
        }
    }
}
