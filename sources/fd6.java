// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fd6 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wla b;

    public /* synthetic */ fd6(wla wlaVar, byte b) {
        this.a = b;
        this.b = wlaVar;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        wla wlaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.I1;
                if (wlaVar != null && "paid".equals(str)) {
                    wlaVar.run();
                    break;
                }
                break;
            default:
                if (wlaVar != null && "paid".equals(str)) {
                    wlaVar.run();
                    break;
                }
                break;
        }
    }
}
