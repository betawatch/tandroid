// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hd6 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wma b;

    public /* synthetic */ hd6(wma wmaVar, byte b) {
        this.a = b;
        this.b = wmaVar;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        wma wmaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.I1;
                if (wmaVar != null && "paid".equals(str)) {
                    wmaVar.run();
                    break;
                }
                break;
            default:
                if (wmaVar != null && "paid".equals(str)) {
                    wmaVar.run();
                    break;
                }
                break;
        }
    }
}
