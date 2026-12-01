// default package

import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a96 implements ohc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i96 b;
    public final /* synthetic */ String c;

    public /* synthetic */ a96(i96 i96Var, String str, byte b) {
        this.a = b;
        this.b = i96Var;
        this.c = str;
    }

    @Override // ohc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        i96 i96Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                i96Var.c();
                if (passkeys != null) {
                    i96Var.u(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        i96Var.x("addPasskeyRow");
                        break;
                    }
                }
                break;
            default:
                s75 s75Var = (s75) obj;
                String str2 = (String) obj2;
                i96Var.c();
                if (s75Var != null) {
                    e S = LaunchActivity.S();
                    if (S != null && S.getContext() != null) {
                        x75.D(S.getContext(), i96Var.b, s75Var, null, S.getResourceProvider(), null, new z86(i96Var, str, (byte) 1));
                        break;
                    }
                } else {
                    if (str2 == null) {
                        str2 = ue6.M0(2131742553, null);
                    }
                    p31.c0(str2);
                    break;
                }
                break;
        }
    }
}
