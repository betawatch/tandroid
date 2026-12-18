// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ac6 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nla b;

    public /* synthetic */ ac6(nla nlaVar, byte b) {
        this.a = b;
        this.b = nlaVar;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        nla nlaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.G1;
                if (nlaVar != null && "paid".equals(str)) {
                    nlaVar.run();
                    break;
                }
                break;
            default:
                if (nlaVar != null && "paid".equals(str)) {
                    nlaVar.run();
                    break;
                }
                break;
        }
    }
}
