// default package

import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u96 implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ba6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ u96(ba6 ba6Var, String str, byte b) {
        this.a = b;
        this.b = ba6Var;
        this.c = str;
    }

    @Override // iic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        ba6 ba6Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                ba6Var.c();
                if (passkeys != null) {
                    ba6Var.u(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        ba6Var.x("addPasskeyRow");
                        break;
                    }
                }
                break;
            default:
                m85 m85Var = (m85) obj;
                String str2 = (String) obj2;
                ba6Var.c();
                if (m85Var != null) {
                    e S = LaunchActivity.S();
                    if (S != null && S.getContext() != null) {
                        r85.D(S.getContext(), ba6Var.b, m85Var, null, S.getResourceProvider(), null, new t96(ba6Var, str, (byte) 1));
                        break;
                    }
                } else {
                    if (str2 == null) {
                        str2 = of6.M0(2131742549, null);
                    }
                    b41.c0(str2);
                    break;
                }
                break;
        }
    }
}
