// default package

import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ga6 implements yjc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ na6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ga6(na6 na6Var, String str, byte b) {
        this.a = b;
        this.b = na6Var;
        this.c = str;
    }

    @Override // yjc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        na6 na6Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                na6Var.c();
                if (passkeys != null) {
                    na6Var.u(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        na6Var.x("addPasskeyRow");
                        break;
                    }
                }
                break;
            default:
                w85 w85Var = (w85) obj;
                String str2 = (String) obj2;
                na6Var.c();
                if (w85Var != null) {
                    e S = LaunchActivity.S();
                    if (S != null && S.getContext() != null) {
                        b95.D(S.getContext(), na6Var.b, w85Var, null, S.getResourceProvider(), null, new fa6(na6Var, str, (byte) 1));
                        break;
                    }
                } else {
                    if (str2 == null) {
                        str2 = ag6.M0(2131742504, null);
                    }
                    c41.c0(str2);
                    break;
                }
                break;
        }
    }
}
