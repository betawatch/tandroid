// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ngf extends xnf {
    public final /* synthetic */ byte r;
    public final /* synthetic */ gq9 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ngf(gq9 gq9Var) {
        super(gq9Var, true);
        this.r = (byte) 4;
        this.s = gq9Var;
    }

    @Override // xnf
    public final void n() {
        byte b = this.r;
        gq9 gq9Var = this.s;
        switch (b) {
            case 0:
                kjf kjfVar = gq9Var.c;
                rjf o = o();
                kjfVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = kjfVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "GET_STATUS");
                    xc7 xc7Var = kjfVar.f;
                    if (xc7Var != null) {
                        jSONObject.put("mediaSessionId", xc7Var.b);
                    }
                } catch (JSONException unused) {
                }
                kjfVar.n(l, jSONObject.toString());
                kjfVar.p.a(l, o);
                break;
            case 1:
                gq9Var.c.a(o(), -1, null);
                break;
            case 2:
                gq9Var.c.a(o(), 1, null);
                break;
            case 3:
                gq9Var.c.a(o(), 0, 2);
                break;
            case 4:
                kjf kjfVar2 = gq9Var.c;
                rjf o2 = o();
                kjfVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = kjfVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", kjfVar2.p());
                } catch (JSONException unused2) {
                }
                kjfVar2.n(l2, jSONObject2.toString());
                kjfVar2.r.a(l2, o2);
                break;
            case 5:
                kjf kjfVar3 = gq9Var.c;
                rjf o3 = o();
                kjfVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = kjfVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "PAUSE");
                    jSONObject3.put("mediaSessionId", kjfVar3.p());
                } catch (JSONException unused3) {
                }
                kjfVar3.n(l3, jSONObject3.toString());
                kjfVar3.k.a(l3, o3);
                break;
            default:
                kjf kjfVar4 = gq9Var.c;
                rjf o4 = o();
                kjfVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = kjfVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put(TeXSymbolParser.TYPE_ATTR, "PLAY");
                    jSONObject4.put("mediaSessionId", kjfVar4.p());
                } catch (JSONException unused4) {
                }
                kjfVar4.n(l4, jSONObject4.toString());
                kjfVar4.l.a(l4, o4);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ngf(gq9 gq9Var, byte b) {
        super(gq9Var, false);
        this.r = b;
        this.s = gq9Var;
    }
}
