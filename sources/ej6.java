// default package

import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ej6 implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ej6(kj6 kj6Var, String str, byte b) {
        this.a = b;
        this.b = kj6Var;
        this.c = str;
    }

    @Override // dyc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        kj6 kj6Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                kj6Var.c();
                if (passkeys != null) {
                    kj6Var.v(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        kj6Var.y("addPasskeyRow");
                        break;
                    }
                }
                break;
            default:
                ah5 ah5Var = (ah5) obj;
                String str2 = (String) obj2;
                kj6Var.c();
                if (ah5Var != null) {
                    e T = LaunchActivity.T();
                    if (T != null && T.getContext() != null) {
                        fh5.D(T.getContext(), kj6Var.b, ah5Var, null, T.getResourceProvider(), null, new dj6(kj6Var, str, (byte) 3));
                        break;
                    }
                } else {
                    if (str2 == null) {
                        str2 = xo6.M0(2131742348, null);
                    }
                    d61.c0(str2);
                    break;
                }
                break;
        }
    }
}
