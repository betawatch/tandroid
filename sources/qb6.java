// default package

import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qb6 implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wb6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ qb6(wb6 wb6Var, String str, byte b) {
        this.a = b;
        this.b = wb6Var;
        this.c = str;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        wb6 wb6Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                wb6Var.c();
                if (passkeys != null) {
                    wb6Var.v(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        wb6Var.y("addPasskeyRow");
                        break;
                    }
                }
                break;
            default:
                ga5 ga5Var = (ga5) obj;
                String str2 = (String) obj2;
                wb6Var.c();
                if (ga5Var != null) {
                    e S = LaunchActivity.S();
                    if (S != null && S.getContext() != null) {
                        la5.D(S.getContext(), wb6Var.b, ga5Var, null, S.getResourceProvider(), null, new pb6(wb6Var, str, (byte) 3));
                        break;
                    }
                } else {
                    if (str2 == null) {
                        str2 = jh6.M0(2131742482, null);
                    }
                    m41.c0(str2);
                    break;
                }
                break;
        }
    }
}
