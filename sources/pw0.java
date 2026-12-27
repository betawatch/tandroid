// default package

import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pw0 implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hy0 b;
    public final /* synthetic */ ey0 c;

    public /* synthetic */ pw0(hy0 hy0Var, ey0 ey0Var, byte b) {
        this.a = b;
        this.b = hy0Var;
        this.c = ey0Var;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        kx0 kx0Var;
        byte b = this.a;
        ey0 ey0Var = this.c;
        hy0 hy0Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                hy0Var.u(ey0Var, "emoji_status_access_requested", hy0.x(str, "status"));
                if (((Boolean) obj).booleanValue() && "allowed".equalsIgnoreCase(str) && (kx0Var = hy0Var.c) != null) {
                    kx0Var.a();
                    break;
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                if (hy0Var.c != null && bool.booleanValue()) {
                    hy0Var.c.w(bool2.booleanValue());
                }
                hy0Var.o0.i(new qw0(hy0Var, ey0Var, (byte) 1));
                break;
            case 2:
                if (((Boolean) obj).booleanValue()) {
                    or0 or0Var = hy0Var.n0;
                    or0Var.e = true;
                    or0Var.i();
                }
                hy0Var.s(ey0Var);
                break;
            case 3:
                Boolean bool3 = (Boolean) obj;
                String str2 = (String) obj2;
                if (bool3.booleanValue()) {
                    hy0Var.n0.e = true;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool3.booleanValue() ? "authorized" : "failed");
                    jSONObject.put("token", str2);
                    hy0Var.u(ey0Var, "biometry_auth_requested", jSONObject);
                    break;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            default:
                String str3 = (String) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (str3 != null) {
                    hy0Var.u(ey0Var, "emoji_status_failed", hy0.x(str3, "error"));
                    break;
                } else {
                    hy0Var.u(ey0Var, "emoji_status_set", null);
                    kx0 kx0Var2 = hy0Var.c;
                    if (kx0Var2 != null) {
                        kx0Var2.d(document);
                        break;
                    }
                }
                break;
        }
    }
}
