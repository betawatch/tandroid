// default package

import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hv0 implements zkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw0 b;
    public final /* synthetic */ xw0 c;

    public /* synthetic */ hv0(zw0 zw0Var, xw0 xw0Var, byte b) {
        this.a = b;
        this.b = zw0Var;
        this.c = xw0Var;
    }

    @Override // zkc
    public final void a(Object obj, Object obj2) {
        dw0 dw0Var;
        byte b = this.a;
        xw0 xw0Var = this.c;
        zw0 zw0Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                zw0Var.u(xw0Var, "emoji_status_access_requested", zw0.x(str, "status"));
                if (((Boolean) obj).booleanValue() && "allowed".equalsIgnoreCase(str) && (dw0Var = zw0Var.c) != null) {
                    dw0Var.a();
                    break;
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                if (zw0Var.c != null && bool.booleanValue()) {
                    zw0Var.c.w(bool2.booleanValue());
                }
                zw0Var.l0.i(new iv0(zw0Var, xw0Var, (byte) 1));
                break;
            case 2:
                if (((Boolean) obj).booleanValue()) {
                    cq0 cq0Var = zw0Var.k0;
                    cq0Var.e = true;
                    cq0Var.i();
                }
                zw0Var.s(xw0Var);
                break;
            case 3:
                Boolean bool3 = (Boolean) obj;
                String str2 = (String) obj2;
                if (bool3.booleanValue()) {
                    zw0Var.k0.e = true;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool3.booleanValue() ? "authorized" : "failed");
                    jSONObject.put("token", str2);
                    zw0Var.u(xw0Var, "biometry_auth_requested", jSONObject);
                    break;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            default:
                String str3 = (String) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (str3 != null) {
                    zw0Var.u(xw0Var, "emoji_status_failed", zw0.x(str3, "error"));
                    break;
                } else {
                    zw0Var.u(xw0Var, "emoji_status_set", null);
                    dw0 dw0Var2 = zw0Var.c;
                    if (dw0Var2 != null) {
                        dw0Var2.d(document);
                        break;
                    }
                }
                break;
        }
    }
}
