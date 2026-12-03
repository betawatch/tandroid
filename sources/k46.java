// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k46 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ caa b;

    public /* synthetic */ k46(caa caaVar, byte b) {
        this.a = b;
        this.b = caaVar;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        caa caaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                if (caaVar != null && "paid".equals(str)) {
                    caaVar.run();
                    break;
                }
                break;
            default:
                if (caaVar != null && "paid".equals(str)) {
                    caaVar.run();
                    break;
                }
                break;
        }
    }
}
