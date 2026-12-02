// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j46 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ caa b;

    public /* synthetic */ j46(caa caaVar, byte b) {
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
