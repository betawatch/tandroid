// default package

import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rc6 implements vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xc6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ rc6(xc6 xc6Var, String str, byte b) {
        this.a = b;
        this.b = xc6Var;
        this.c = str;
    }

    @Override // vmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        xc6 xc6Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                xc6Var.c();
                if (passkeys != null) {
                    xc6Var.v(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        xc6Var.y("addPasskeyRow");
                        break;
                    }
                }
                break;
            default:
                db5 db5Var = (db5) obj;
                String str2 = (String) obj2;
                xc6Var.c();
                if (db5Var != null) {
                    e S = LaunchActivity.S();
                    if (S != null && S.getContext() != null) {
                        ib5.D(S.getContext(), xc6Var.b, db5Var, null, S.getResourceProvider(), null, new qc6(xc6Var, str, (byte) 3));
                        break;
                    }
                } else {
                    if (str2 == null) {
                        str2 = ki6.M0(2131742462, null);
                    }
                    m41.c0(str2);
                    break;
                }
                break;
        }
    }
}
