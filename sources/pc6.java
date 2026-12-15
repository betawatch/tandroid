// default package

import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pc6 implements smc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vc6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ pc6(vc6 vc6Var, String str, byte b) {
        this.a = b;
        this.b = vc6Var;
        this.c = str;
    }

    @Override // smc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        vc6 vc6Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                vc6Var.c();
                if (passkeys != null) {
                    vc6Var.v(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        vc6Var.y("addPasskeyRow");
                        break;
                    }
                }
                break;
            default:
                ab5 ab5Var = (ab5) obj;
                String str2 = (String) obj2;
                vc6Var.c();
                if (ab5Var != null) {
                    e S = LaunchActivity.S();
                    if (S != null && S.getContext() != null) {
                        fb5.D(S.getContext(), vc6Var.b, ab5Var, null, S.getResourceProvider(), null, new oc6(vc6Var, str, (byte) 3));
                        break;
                    }
                } else {
                    if (str2 == null) {
                        str2 = ii6.M0(2131742462, null);
                    }
                    m41.c0(str2);
                    break;
                }
                break;
        }
    }
}
