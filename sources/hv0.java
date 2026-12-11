// default package

import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hv0 implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw0 b;
    public final /* synthetic */ ww0 c;

    public /* synthetic */ hv0(zw0 zw0Var, ww0 ww0Var, byte b) {
        this.a = b;
        this.b = zw0Var;
        this.c = ww0Var;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        cw0 cw0Var;
        byte b = this.a;
        ww0 ww0Var = this.c;
        zw0 zw0Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                zw0Var.u(ww0Var, "emoji_status_access_requested", zw0.x(str, "status"));
                if (((Boolean) obj).booleanValue() && "allowed".equalsIgnoreCase(str) && (cw0Var = zw0Var.c) != null) {
                    cw0Var.a();
                    break;
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                if (zw0Var.c != null && bool.booleanValue()) {
                    zw0Var.c.w(bool2.booleanValue());
                }
                zw0Var.l0.i(new iv0(zw0Var, ww0Var, (byte) 1));
                break;
            case 2:
                if (((Boolean) obj).booleanValue()) {
                    dq0 dq0Var = zw0Var.k0;
                    dq0Var.e = true;
                    dq0Var.i();
                }
                zw0Var.s(ww0Var);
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
                    zw0Var.u(ww0Var, "biometry_auth_requested", jSONObject);
                    break;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            default:
                String str3 = (String) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (str3 != null) {
                    zw0Var.u(ww0Var, "emoji_status_failed", zw0.x(str3, "error"));
                    break;
                } else {
                    zw0Var.u(ww0Var, "emoji_status_set", null);
                    cw0 cw0Var2 = zw0Var.c;
                    if (cw0Var2 != null) {
                        cw0Var2.d(document);
                        break;
                    }
                }
                break;
        }
    }
}
