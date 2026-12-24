// default package

import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dd6 implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jd6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ dd6(jd6 jd6Var, String str, byte b) {
        this.a = b;
        this.b = jd6Var;
        this.c = str;
    }

    @Override // vpc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        jd6 jd6Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                jd6Var.c();
                if (passkeys != null) {
                    jd6Var.v(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        jd6Var.y("addPasskeyRow");
                        break;
                    }
                }
                break;
            default:
                kb5 kb5Var = (kb5) obj;
                String str2 = (String) obj2;
                jd6Var.c();
                if (kb5Var != null) {
                    e T = LaunchActivity.T();
                    if (T != null && T.getContext() != null) {
                        pb5.D(T.getContext(), jd6Var.b, kb5Var, null, T.getResourceProvider(), null, new cd6(jd6Var, str, (byte) 3));
                        break;
                    }
                } else {
                    if (str2 == null) {
                        str2 = wi6.M0(2131742379, null);
                    }
                    j41.c0(str2);
                    break;
                }
                break;
        }
    }
}
