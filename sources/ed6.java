// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ed6 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ena b;

    public /* synthetic */ ed6(ena enaVar, byte b) {
        this.a = b;
        this.b = enaVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        ena enaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.J1;
                if (enaVar != null && "paid".equals(str)) {
                    enaVar.run();
                    break;
                }
                break;
            default:
                if (enaVar != null && "paid".equals(str)) {
                    enaVar.run();
                    break;
                }
                break;
        }
    }
}
