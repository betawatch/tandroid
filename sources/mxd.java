// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class mxd extends w4e {
    public final /* synthetic */ byte r;
    public final /* synthetic */ lq9 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mxd(lq9 lq9Var) {
        super(lq9Var, true);
        this.r = (byte) 4;
        this.s = lq9Var;
    }

    @Override // w4e
    public final void n() {
        byte b = this.r;
        lq9 lq9Var = this.s;
        switch (b) {
            case 0:
                j0e j0eVar = lq9Var.c;
                q0e o = o();
                j0eVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = j0eVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "GET_STATUS");
                    ed7 ed7Var = j0eVar.f;
                    if (ed7Var != null) {
                        jSONObject.put("mediaSessionId", ed7Var.b);
                    }
                } catch (JSONException unused) {
                }
                j0eVar.n(l, jSONObject.toString());
                j0eVar.p.a(l, o);
                break;
            case 1:
                lq9Var.c.a(o(), -1, null);
                break;
            case 2:
                lq9Var.c.a(o(), 1, null);
                break;
            case 3:
                lq9Var.c.a(o(), 0, 2);
                break;
            case 4:
                j0e j0eVar2 = lq9Var.c;
                q0e o2 = o();
                j0eVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = j0eVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", j0eVar2.p());
                } catch (JSONException unused2) {
                }
                j0eVar2.n(l2, jSONObject2.toString());
                j0eVar2.r.a(l2, o2);
                break;
            case 5:
                j0e j0eVar3 = lq9Var.c;
                q0e o3 = o();
                j0eVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = j0eVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "PAUSE");
                    jSONObject3.put("mediaSessionId", j0eVar3.p());
                } catch (JSONException unused3) {
                }
                j0eVar3.n(l3, jSONObject3.toString());
                j0eVar3.k.a(l3, o3);
                break;
            default:
                j0e j0eVar4 = lq9Var.c;
                q0e o4 = o();
                j0eVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = j0eVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put(TeXSymbolParser.TYPE_ATTR, "PLAY");
                    jSONObject4.put("mediaSessionId", j0eVar4.p());
                } catch (JSONException unused4) {
                }
                j0eVar4.n(l4, jSONObject4.toString());
                j0eVar4.l.a(l4, o4);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mxd(lq9 lq9Var, byte b) {
        super(lq9Var, false);
        this.r = b;
        this.s = lq9Var;
    }
}
