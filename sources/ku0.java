// default package

import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ku0 implements ohc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw0 b;
    public final /* synthetic */ aw0 c;

    public /* synthetic */ ku0(cw0 cw0Var, aw0 aw0Var, byte b) {
        this.a = b;
        this.b = cw0Var;
        this.c = aw0Var;
    }

    @Override // ohc
    public final void a(Object obj, Object obj2) {
        gv0 gv0Var;
        byte b = this.a;
        aw0 aw0Var = this.c;
        cw0 cw0Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                cw0Var.u(aw0Var, "emoji_status_access_requested", cw0.x(str, "status"));
                if (((Boolean) obj).booleanValue() && "allowed".equalsIgnoreCase(str) && (gv0Var = cw0Var.c) != null) {
                    gv0Var.a();
                    break;
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                if (cw0Var.c != null && bool.booleanValue()) {
                    cw0Var.c.w(bool2.booleanValue());
                }
                cw0Var.l0.i(new lu0(cw0Var, aw0Var, (byte) 1));
                break;
            case 2:
                if (((Boolean) obj).booleanValue()) {
                    fp0 fp0Var = cw0Var.k0;
                    fp0Var.e = true;
                    fp0Var.i();
                }
                cw0Var.s(aw0Var);
                break;
            case 3:
                Boolean bool3 = (Boolean) obj;
                String str2 = (String) obj2;
                if (bool3.booleanValue()) {
                    cw0Var.k0.e = true;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool3.booleanValue() ? "authorized" : "failed");
                    jSONObject.put("token", str2);
                    cw0Var.u(aw0Var, "biometry_auth_requested", jSONObject);
                    break;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            default:
                String str3 = (String) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (str3 != null) {
                    cw0Var.u(aw0Var, "emoji_status_failed", cw0.x(str3, "error"));
                    break;
                } else {
                    cw0Var.u(aw0Var, "emoji_status_set", null);
                    gv0 gv0Var2 = cw0Var.c;
                    if (gv0Var2 != null) {
                        gv0Var2.d(document);
                        break;
                    }
                }
                break;
        }
    }
}
