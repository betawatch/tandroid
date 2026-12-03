// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
