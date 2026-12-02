// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k46 implements a88 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ caa b;

    public /* synthetic */ k46(caa caaVar, byte b) {
        this.a = b;
        this.b = caaVar;
    }

    @Override // a88
    public final void c(int i) {
        byte b = this.a;
        caa caaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                if (i == 1) {
                    caaVar.run();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    caaVar.run();
                    break;
                }
                break;
        }
    }
}
