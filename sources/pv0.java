// default package

import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pv0 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hx0 b;
    public final /* synthetic */ ex0 c;

    public /* synthetic */ pv0(hx0 hx0Var, ex0 ex0Var, byte b) {
        this.a = b;
        this.b = hx0Var;
        this.c = ex0Var;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        kw0 kw0Var;
        byte b = this.a;
        ex0 ex0Var = this.c;
        hx0 hx0Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                hx0Var.u(ex0Var, "emoji_status_access_requested", hx0.x(str, "status"));
                if (((Boolean) obj).booleanValue() && "allowed".equalsIgnoreCase(str) && (kw0Var = hx0Var.c) != null) {
                    kw0Var.g();
                    break;
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                if (hx0Var.c != null && bool.booleanValue()) {
                    hx0Var.c.p0(bool2.booleanValue());
                }
                hx0Var.o0.i(new qv0(hx0Var, ex0Var, (byte) 1));
                break;
            case 2:
                if (((Boolean) obj).booleanValue()) {
                    qq0 qq0Var = hx0Var.n0;
                    qq0Var.e = true;
                    qq0Var.i();
                }
                hx0Var.s(ex0Var);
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
                    hx0Var.u(ex0Var, "biometry_auth_requested", jSONObject);
                    break;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            default:
                String str3 = (String) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (str3 != null) {
                    hx0Var.u(ex0Var, "emoji_status_failed", hx0.x(str3, "error"));
                    break;
                } else {
                    hx0Var.u(ex0Var, "emoji_status_set", null);
                    kw0 kw0Var2 = hx0Var.c;
                    if (kw0Var2 != null) {
                        kw0Var2.m(document);
                        break;
                    }
                }
                break;
        }
    }
}
