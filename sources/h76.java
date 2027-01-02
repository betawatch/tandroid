// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class h76 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m76 b;
    public final /* synthetic */ String c;

    public /* synthetic */ h76(m76 m76Var, String str, byte b) {
        this.a = b;
        this.b = m76Var;
        this.c = str;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        m76 m76Var = this.b;
        switch (b) {
            case 0:
                ned nedVar = (ned) obj;
                m76Var.c();
                if (nedVar != null) {
                    m76Var.v(new PasskeysActivity(nedVar.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        m76Var.y("addPasskeyRow");
                        break;
                    }
                }
                break;
            default:
                a85 a85Var = (a85) obj;
                String str2 = (String) obj2;
                m76Var.c();
                if (a85Var != null) {
                    e T = LaunchActivity.T();
                    if (T != null && T.getContext() != null) {
                        e85.D(T.getContext(), m76Var.b, a85Var, null, T.getResourceProvider(), null, new g76(m76Var, str, (byte) 3));
                        break;
                    }
                } else {
                    if (str2 == null) {
                        str2 = md6.M0(2131742252, null);
                    }
                    d41.d0(str2);
                    break;
                }
                break;
        }
    }
}
