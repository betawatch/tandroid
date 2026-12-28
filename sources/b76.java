// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b76 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uca b;

    public /* synthetic */ b76(uca ucaVar, byte b) {
        this.a = b;
        this.b = ucaVar;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        uca ucaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.I1;
                if (ucaVar != null && "paid".equals(str)) {
                    ucaVar.run();
                    break;
                }
                break;
            default:
                if (ucaVar != null && "paid".equals(str)) {
                    ucaVar.run();
                    break;
                }
                break;
        }
    }
}
