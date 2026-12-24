// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c76 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ofa b;

    public /* synthetic */ c76(ofa ofaVar, byte b) {
        this.a = b;
        this.b = ofaVar;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        ofa ofaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.G1;
                if (ofaVar != null && "paid".equals(str)) {
                    ofaVar.run();
                    break;
                }
                break;
            default:
                if (ofaVar != null && "paid".equals(str)) {
                    ofaVar.run();
                    break;
                }
                break;
        }
    }
}
