// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o36 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n9a b;

    public /* synthetic */ o36(n9a n9aVar, byte b) {
        this.a = b;
        this.b = n9aVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        n9a n9aVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                if (n9aVar != null && "paid".equals(str)) {
                    n9aVar.run();
                    break;
                }
                break;
            default:
                if (n9aVar != null && "paid".equals(str)) {
                    n9aVar.run();
                    break;
                }
                break;
        }
    }
}
