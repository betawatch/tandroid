// default package

import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a76 implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h76 b;
    public final /* synthetic */ String c;

    public /* synthetic */ a76(h76 h76Var, String str, byte b) {
        this.a = b;
        this.b = h76Var;
        this.c = str;
    }

    @Override // zec
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        h76 h76Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                h76Var.c();
                if (passkeys != null) {
                    h76Var.u(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        h76Var.x("addPasskeyRow");
                        break;
                    }
                }
                break;
            default:
                s55 s55Var = (s55) obj;
                String str2 = (String) obj2;
                h76Var.c();
                if (s55Var != null) {
                    e S = LaunchActivity.S();
                    if (S != null && S.getContext() != null) {
                        x55.D(S.getContext(), h76Var.b, s55Var, null, S.getResourceProvider(), null, new z66(h76Var, str, (byte) 1));
                        break;
                    }
                } else {
                    if (str2 == null) {
                        str2 = sc6.M0(2131742614, null);
                    }
                    e31.c0(str2);
                    break;
                }
                break;
        }
    }
}
