// default package

import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mc6 implements jmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sc6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ mc6(sc6 sc6Var, String str, byte b) {
        this.a = b;
        this.b = sc6Var;
        this.c = str;
    }

    @Override // jmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        sc6 sc6Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                sc6Var.c();
                if (passkeys != null) {
                    sc6Var.v(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        sc6Var.y("addPasskeyRow");
                        break;
                    }
                }
                break;
            default:
                xa5 xa5Var = (xa5) obj;
                String str2 = (String) obj2;
                sc6Var.c();
                if (xa5Var != null) {
                    e S = LaunchActivity.S();
                    if (S != null && S.getContext() != null) {
                        cb5.D(S.getContext(), sc6Var.b, xa5Var, null, S.getResourceProvider(), null, new lc6(sc6Var, str, (byte) 3));
                        break;
                    }
                } else {
                    if (str2 == null) {
                        str2 = fi6.M0(2131742462, null);
                    }
                    m41.c0(str2);
                    break;
                }
                break;
        }
    }
}
