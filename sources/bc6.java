// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class bc6 implements ki8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nla b;

    public /* synthetic */ bc6(nla nlaVar, byte b) {
        this.a = b;
        this.b = nlaVar;
    }

    @Override // ki8
    public final void c(int i) {
        byte b = this.a;
        nla nlaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.G1;
                if (i == 1) {
                    nlaVar.run();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    nlaVar.run();
                    break;
                }
                break;
        }
    }
}
