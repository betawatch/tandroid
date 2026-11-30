// default package

import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e86 implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k86 b;
    public final /* synthetic */ String c;

    public /* synthetic */ e86(k86 k86Var, String str, byte b) {
        this.a = b;
        this.b = k86Var;
        this.c = str;
    }

    @Override // ggc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        k86 k86Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                k86Var.c();
                if (passkeys != null) {
                    k86Var.u(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        k86Var.x("addPasskeyRow");
                        break;
                    }
                }
                break;
            default:
                v65 v65Var = (v65) obj;
                String str2 = (String) obj2;
                k86Var.c();
                if (v65Var != null) {
                    e S = LaunchActivity.S();
                    if (S != null && S.getContext() != null) {
                        a75.D(S.getContext(), k86Var.b, v65Var, null, S.getResourceProvider(), null, new d86(k86Var, str, (byte) 1));
                        break;
                    }
                } else {
                    if (str2 == null) {
                        str2 = xd6.M0(2131742555, null);
                    }
                    e31.c0(str2);
                    break;
                }
                break;
        }
    }
}
