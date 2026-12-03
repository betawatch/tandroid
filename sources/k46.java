// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
