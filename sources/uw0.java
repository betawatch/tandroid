// default package

import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uw0 implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ my0 b;
    public final /* synthetic */ jy0 c;

    public /* synthetic */ uw0(my0 my0Var, jy0 jy0Var, byte b) {
        this.a = b;
        this.b = my0Var;
        this.c = jy0Var;
    }

    @Override // dyc
    public final void a(Object obj, Object obj2) {
        px0 px0Var;
        byte b = this.a;
        jy0 jy0Var = this.c;
        my0 my0Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                my0Var.u(jy0Var, "emoji_status_access_requested", my0.x(str, "status"));
                if (((Boolean) obj).booleanValue() && "allowed".equalsIgnoreCase(str) && (px0Var = my0Var.c) != null) {
                    px0Var.a();
                    break;
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                if (my0Var.c != null && bool.booleanValue()) {
                    my0Var.c.w(bool2.booleanValue());
                }
                my0Var.o0.i(new vw0(my0Var, jy0Var, (byte) 1));
                break;
            case 2:
                if (((Boolean) obj).booleanValue()) {
                    tr0 tr0Var = my0Var.n0;
                    tr0Var.e = true;
                    tr0Var.i();
                }
                my0Var.s(jy0Var);
                break;
            case 3:
                Boolean bool3 = (Boolean) obj;
                String str2 = (String) obj2;
                if (bool3.booleanValue()) {
                    my0Var.n0.e = true;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool3.booleanValue() ? "authorized" : "failed");
                    jSONObject.put("token", str2);
                    my0Var.u(jy0Var, "biometry_auth_requested", jSONObject);
                    break;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            default:
                String str3 = (String) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (str3 != null) {
                    my0Var.u(jy0Var, "emoji_status_failed", my0.x(str3, "error"));
                    break;
                } else {
                    my0Var.u(jy0Var, "emoji_status_set", null);
                    px0 px0Var2 = my0Var.c;
                    if (px0Var2 != null) {
                        px0Var2.d(document);
                        break;
                    }
                }
                break;
        }
    }
}
