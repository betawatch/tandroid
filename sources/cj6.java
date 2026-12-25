// default package

import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class cj6 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ cj6(ij6 ij6Var, String str, byte b) {
        this.a = b;
        this.b = ij6Var;
        this.c = str;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        ij6 ij6Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                ij6Var.c();
                if (passkeys != null) {
                    ij6Var.v(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        ij6Var.y("addPasskeyRow");
                        break;
                    }
                }
                break;
            default:
                wg5 wg5Var = (wg5) obj;
                String str2 = (String) obj2;
                ij6Var.c();
                if (wg5Var != null) {
                    e T = LaunchActivity.T();
                    if (T != null && T.getContext() != null) {
                        bh5.D(T.getContext(), ij6Var.b, wg5Var, null, T.getResourceProvider(), null, new bj6(ij6Var, str, (byte) 3));
                        break;
                    }
                } else {
                    if (str2 == null) {
                        str2 = uo6.M0(2131742351, null);
                    }
                    b61.c0(str2);
                    break;
                }
                break;
        }
    }
}
