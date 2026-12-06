// default package

import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class cv0 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uw0 b;
    public final /* synthetic */ sw0 c;

    public /* synthetic */ cv0(uw0 uw0Var, sw0 sw0Var, byte b) {
        this.a = b;
        this.b = uw0Var;
        this.c = sw0Var;
    }

    @Override // fkc
    public final void a(Object obj, Object obj2) {
        yv0 yv0Var;
        byte b = this.a;
        sw0 sw0Var = this.c;
        uw0 uw0Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                uw0Var.u(sw0Var, "emoji_status_access_requested", uw0.x(str, "status"));
                if (((Boolean) obj).booleanValue() && "allowed".equalsIgnoreCase(str) && (yv0Var = uw0Var.c) != null) {
                    yv0Var.a();
                    break;
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                if (uw0Var.c != null && bool.booleanValue()) {
                    uw0Var.c.w(bool2.booleanValue());
                }
                uw0Var.l0.i(new dv0(uw0Var, sw0Var, (byte) 1));
                break;
            case 2:
                if (((Boolean) obj).booleanValue()) {
                    xp0 xp0Var = uw0Var.k0;
                    xp0Var.e = true;
                    xp0Var.i();
                }
                uw0Var.s(sw0Var);
                break;
            case 3:
                Boolean bool3 = (Boolean) obj;
                String str2 = (String) obj2;
                if (bool3.booleanValue()) {
                    uw0Var.k0.e = true;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool3.booleanValue() ? "authorized" : "failed");
                    jSONObject.put("token", str2);
                    uw0Var.u(sw0Var, "biometry_auth_requested", jSONObject);
                    break;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            default:
                String str3 = (String) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (str3 != null) {
                    uw0Var.u(sw0Var, "emoji_status_failed", uw0.x(str3, "error"));
                    break;
                } else {
                    uw0Var.u(sw0Var, "emoji_status_set", null);
                    yv0 yv0Var2 = uw0Var.c;
                    if (yv0Var2 != null) {
                        yv0Var2.d(document);
                        break;
                    }
                }
                break;
        }
    }
}
