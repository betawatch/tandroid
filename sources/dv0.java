// default package

import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dv0 implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vw0 b;
    public final /* synthetic */ sw0 c;

    public /* synthetic */ dv0(vw0 vw0Var, sw0 sw0Var, byte b) {
        this.a = b;
        this.b = vw0Var;
        this.c = sw0Var;
    }

    @Override // vpc
    public final void a(Object obj, Object obj2) {
        yv0 yv0Var;
        byte b = this.a;
        sw0 sw0Var = this.c;
        vw0 vw0Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                vw0Var.u(sw0Var, "emoji_status_access_requested", vw0.x(str, "status"));
                if (((Boolean) obj).booleanValue() && "allowed".equalsIgnoreCase(str) && (yv0Var = vw0Var.c) != null) {
                    yv0Var.a();
                    break;
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                if (vw0Var.c != null && bool.booleanValue()) {
                    vw0Var.c.w(bool2.booleanValue());
                }
                vw0Var.l0.i(new ev0(vw0Var, sw0Var, (byte) 1));
                break;
            case 2:
                if (((Boolean) obj).booleanValue()) {
                    bq0 bq0Var = vw0Var.k0;
                    bq0Var.e = true;
                    bq0Var.i();
                }
                vw0Var.s(sw0Var);
                break;
            case 3:
                Boolean bool3 = (Boolean) obj;
                String str2 = (String) obj2;
                if (bool3.booleanValue()) {
                    vw0Var.k0.e = true;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool3.booleanValue() ? "authorized" : "failed");
                    jSONObject.put("token", str2);
                    vw0Var.u(sw0Var, "biometry_auth_requested", jSONObject);
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            default:
                String str3 = (String) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (str3 != null) {
                    vw0Var.u(sw0Var, "emoji_status_failed", vw0.x(str3, "error"));
                    break;
                } else {
                    vw0Var.u(sw0Var, "emoji_status_set", null);
                    yv0 yv0Var2 = vw0Var.c;
                    if (yv0Var2 != null) {
                        yv0Var2.d(document);
                        break;
                    }
                }
                break;
        }
    }
}
