// default package

import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b96 implements lhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i96 b;
    public final /* synthetic */ String c;

    public /* synthetic */ b96(i96 i96Var, String str, byte b) {
        this.a = b;
        this.b = i96Var;
        this.c = str;
    }

    @Override // lhc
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
                t75 t75Var = (t75) obj;
                String str2 = (String) obj2;
                i96Var.c();
                if (t75Var != null) {
                    e S = LaunchActivity.S();
                    if (S != null && S.getContext() != null) {
                        y75.D(S.getContext(), i96Var.b, t75Var, null, S.getResourceProvider(), null, new a96(i96Var, str, (byte) 1));
                        break;
                    }
                } else {
                    if (str2 == null) {
                        str2 = ve6.M0(2131742555, null);
                    }
                    p31.c0(str2);
                    break;
                }
                break;
        }
    }
}
