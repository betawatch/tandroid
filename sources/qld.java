// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qld extends gtd {
    public final /* synthetic */ byte r;
    public final /* synthetic */ ui9 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qld(ui9 ui9Var) {
        super(ui9Var, true);
        this.r = (byte) 4;
        this.s = ui9Var;
    }

    @Override // gtd
    public final void n() {
        byte b = this.r;
        ui9 ui9Var = this.s;
        switch (b) {
            case 0:
                sod sodVar = ui9Var.c;
                zod o = o();
                sodVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = sodVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "GET_STATUS");
                    n67 n67Var = sodVar.f;
                    if (n67Var != null) {
                        jSONObject.put("mediaSessionId", n67Var.b);
                    }
                } catch (JSONException unused) {
                }
                sodVar.n(l, jSONObject.toString());
                sodVar.p.a(l, o);
                break;
            case 1:
                ui9Var.c.a(o(), -1, null);
                break;
            case 2:
                ui9Var.c.a(o(), 1, null);
                break;
            case 3:
                ui9Var.c.a(o(), 0, 2);
                break;
            case 4:
                sod sodVar2 = ui9Var.c;
                zod o2 = o();
                sodVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = sodVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", sodVar2.p());
                } catch (JSONException unused2) {
                }
                sodVar2.n(l2, jSONObject2.toString());
                sodVar2.r.a(l2, o2);
                break;
            case 5:
                sod sodVar3 = ui9Var.c;
                zod o3 = o();
                sodVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = sodVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "PAUSE");
                    jSONObject3.put("mediaSessionId", sodVar3.p());
                } catch (JSONException unused3) {
                }
                sodVar3.n(l3, jSONObject3.toString());
                sodVar3.k.a(l3, o3);
                break;
            default:
                sod sodVar4 = ui9Var.c;
                zod o4 = o();
                sodVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = sodVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put(TeXSymbolParser.TYPE_ATTR, "PLAY");
                    jSONObject4.put("mediaSessionId", sodVar4.p());
                } catch (JSONException unused4) {
                }
                sodVar4.n(l4, jSONObject4.toString());
                sodVar4.l.a(l4, o4);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qld(ui9 ui9Var, byte b) {
        super(ui9Var, false);
        this.r = b;
        this.s = ui9Var;
    }
}
