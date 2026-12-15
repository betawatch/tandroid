// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class hld extends wsd {
    public final /* synthetic */ byte r;
    public final /* synthetic */ ri9 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hld(ri9 ri9Var) {
        super(ri9Var, true);
        this.r = (byte) 4;
        this.s = ri9Var;
    }

    @Override // wsd
    public final void n() {
        byte b = this.r;
        ri9 ri9Var = this.s;
        switch (b) {
            case 0:
                iod iodVar = ri9Var.c;
                pod o = o();
                iodVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = iodVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "GET_STATUS");
                    k67 k67Var = iodVar.f;
                    if (k67Var != null) {
                        jSONObject.put("mediaSessionId", k67Var.b);
                    }
                } catch (JSONException unused) {
                }
                iodVar.n(l, jSONObject.toString());
                iodVar.p.a(l, o);
                break;
            case 1:
                ri9Var.c.a(o(), -1, null);
                break;
            case 2:
                ri9Var.c.a(o(), 1, null);
                break;
            case 3:
                ri9Var.c.a(o(), 0, 2);
                break;
            case 4:
                iod iodVar2 = ri9Var.c;
                pod o2 = o();
                iodVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = iodVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", iodVar2.p());
                } catch (JSONException unused2) {
                }
                iodVar2.n(l2, jSONObject2.toString());
                iodVar2.r.a(l2, o2);
                break;
            case 5:
                iod iodVar3 = ri9Var.c;
                pod o3 = o();
                iodVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = iodVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "PAUSE");
                    jSONObject3.put("mediaSessionId", iodVar3.p());
                } catch (JSONException unused3) {
                }
                iodVar3.n(l3, jSONObject3.toString());
                iodVar3.k.a(l3, o3);
                break;
            default:
                iod iodVar4 = ri9Var.c;
                pod o4 = o();
                iodVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = iodVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put(TeXSymbolParser.TYPE_ATTR, "PLAY");
                    jSONObject4.put("mediaSessionId", iodVar4.p());
                } catch (JSONException unused4) {
                }
                iodVar4.n(l4, jSONObject4.toString());
                iodVar4.l.a(l4, o4);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hld(ri9 ri9Var, byte b) {
        super(ri9Var, false);
        this.r = b;
        this.s = ri9Var;
    }
}
