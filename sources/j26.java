// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j26 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j7a b;

    public /* synthetic */ j26(j7a j7aVar, byte b) {
        this.a = b;
        this.b = j7aVar;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        j7a j7aVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                if (j7aVar != null && "paid".equals(str)) {
                    j7aVar.run();
                    break;
                }
                break;
            default:
                if (j7aVar != null && "paid".equals(str)) {
                    j7aVar.run();
                    break;
                }
                break;
        }
    }
}
