// default package

import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ev0 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ww0 b;
    public final /* synthetic */ uw0 c;

    public /* synthetic */ ev0(ww0 ww0Var, uw0 uw0Var, byte b) {
        this.a = b;
        this.b = ww0Var;
        this.c = uw0Var;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        aw0 aw0Var;
        byte b = this.a;
        uw0 uw0Var = this.c;
        ww0 ww0Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                ww0Var.u(uw0Var, "emoji_status_access_requested", ww0.x(str, "status"));
                if (((Boolean) obj).booleanValue() && "allowed".equalsIgnoreCase(str) && (aw0Var = ww0Var.c) != null) {
                    aw0Var.c();
                    break;
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                if (ww0Var.c != null && bool.booleanValue()) {
                    ww0Var.c.T(bool2.booleanValue());
                }
                ww0Var.o0.i(new fv0(ww0Var, uw0Var, (byte) 1));
                break;
            case 2:
                if (((Boolean) obj).booleanValue()) {
                    iq0 iq0Var = ww0Var.n0;
                    iq0Var.e = true;
                    iq0Var.i();
                }
                ww0Var.s(uw0Var);
                break;
            case 3:
                Boolean bool3 = (Boolean) obj;
                String str2 = (String) obj2;
                if (bool3.booleanValue()) {
                    ww0Var.n0.e = true;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool3.booleanValue() ? "authorized" : "failed");
                    jSONObject.put("token", str2);
                    ww0Var.u(uw0Var, "biometry_auth_requested", jSONObject);
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            default:
                String str3 = (String) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (str3 != null) {
                    ww0Var.u(uw0Var, "emoji_status_failed", ww0.x(str3, "error"));
                    break;
                } else {
                    ww0Var.u(uw0Var, "emoji_status_set", null);
                    aw0 aw0Var2 = ww0Var.c;
                    if (aw0Var2 != null) {
                        aw0Var2.l(document);
                        break;
                    }
                }
                break;
        }
    }
}
