// default package

import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class tw0 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ly0 b;
    public final /* synthetic */ iy0 c;

    public /* synthetic */ tw0(ly0 ly0Var, iy0 iy0Var, byte b) {
        this.a = b;
        this.b = ly0Var;
        this.c = iy0Var;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        ox0 ox0Var;
        byte b = this.a;
        iy0 iy0Var = this.c;
        ly0 ly0Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                ly0Var.u(iy0Var, "emoji_status_access_requested", ly0.x(str, "status"));
                if (((Boolean) obj).booleanValue() && "allowed".equalsIgnoreCase(str) && (ox0Var = ly0Var.c) != null) {
                    ox0Var.a();
                    break;
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                if (ly0Var.c != null && bool.booleanValue()) {
                    ly0Var.c.w(bool2.booleanValue());
                }
                ly0Var.o0.i(new uw0(ly0Var, iy0Var, (byte) 1));
                break;
            case 2:
                if (((Boolean) obj).booleanValue()) {
                    sr0 sr0Var = ly0Var.n0;
                    sr0Var.e = true;
                    sr0Var.i();
                }
                ly0Var.s(iy0Var);
                break;
            case 3:
                Boolean bool3 = (Boolean) obj;
                String str2 = (String) obj2;
                if (bool3.booleanValue()) {
                    ly0Var.n0.e = true;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool3.booleanValue() ? "authorized" : "failed");
                    jSONObject.put("token", str2);
                    ly0Var.u(iy0Var, "biometry_auth_requested", jSONObject);
                    break;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            default:
                String str3 = (String) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (str3 != null) {
                    ly0Var.u(iy0Var, "emoji_status_failed", ly0.x(str3, "error"));
                    break;
                } else {
                    ly0Var.u(iy0Var, "emoji_status_set", null);
                    ox0 ox0Var2 = ly0Var.c;
                    if (ox0Var2 != null) {
                        ox0Var2.d(document);
                        break;
                    }
                }
                break;
        }
    }
}
