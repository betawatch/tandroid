// default package

import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class pv0 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hx0 b;
    public final /* synthetic */ fx0 c;

    public /* synthetic */ pv0(hx0 hx0Var, fx0 fx0Var, byte b) {
        this.a = b;
        this.b = hx0Var;
        this.c = fx0Var;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        lw0 lw0Var;
        byte b = this.a;
        fx0 fx0Var = this.c;
        hx0 hx0Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                hx0Var.u(fx0Var, "emoji_status_access_requested", hx0.x(str, "status"));
                if (((Boolean) obj).booleanValue() && "allowed".equalsIgnoreCase(str) && (lw0Var = hx0Var.c) != null) {
                    lw0Var.g();
                    break;
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                if (hx0Var.c != null && bool.booleanValue()) {
                    hx0Var.c.u0(bool2.booleanValue());
                }
                hx0Var.o0.i(new qv0(hx0Var, fx0Var, (byte) 1));
                break;
            case 2:
                if (((Boolean) obj).booleanValue()) {
                    qq0 qq0Var = hx0Var.n0;
                    qq0Var.e = true;
                    qq0Var.i();
                }
                hx0Var.s(fx0Var);
                break;
            case 3:
                Boolean bool3 = (Boolean) obj;
                String str2 = (String) obj2;
                if (bool3.booleanValue()) {
                    hx0Var.n0.e = true;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool3.booleanValue() ? "authorized" : "failed");
                    jSONObject.put("token", str2);
                    hx0Var.u(fx0Var, "biometry_auth_requested", jSONObject);
                    break;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            default:
                String str3 = (String) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (str3 != null) {
                    hx0Var.u(fx0Var, "emoji_status_failed", hx0.x(str3, "error"));
                    break;
                } else {
                    hx0Var.u(fx0Var, "emoji_status_set", null);
                    lw0 lw0Var2 = hx0Var.c;
                    if (lw0Var2 != null) {
                        lw0Var2.m(document);
                        break;
                    }
                }
                break;
        }
    }
}
