// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class cpd extends twd {
    public final /* synthetic */ byte r;
    public final /* synthetic */ sk9 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cpd(sk9 sk9Var) {
        super(sk9Var, true);
        this.r = (byte) 4;
        this.s = sk9Var;
    }

    @Override // twd
    public final void n() {
        byte b = this.r;
        sk9 sk9Var = this.s;
        switch (b) {
            case 0:
                esd esdVar = sk9Var.c;
                lsd o = o();
                esdVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = esdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "GET_STATUS");
                    t77 t77Var = esdVar.f;
                    if (t77Var != null) {
                        jSONObject.put("mediaSessionId", t77Var.b);
                    }
                } catch (JSONException unused) {
                }
                esdVar.n(l, jSONObject.toString());
                esdVar.p.a(l, o);
                break;
            case 1:
                sk9Var.c.a(o(), -1, null);
                break;
            case 2:
                sk9Var.c.a(o(), 1, null);
                break;
            case 3:
                sk9Var.c.a(o(), 0, 2);
                break;
            case 4:
                esd esdVar2 = sk9Var.c;
                lsd o2 = o();
                esdVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = esdVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", esdVar2.p());
                } catch (JSONException unused2) {
                }
                esdVar2.n(l2, jSONObject2.toString());
                esdVar2.r.a(l2, o2);
                break;
            case 5:
                esd esdVar3 = sk9Var.c;
                lsd o3 = o();
                esdVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = esdVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "PAUSE");
                    jSONObject3.put("mediaSessionId", esdVar3.p());
                } catch (JSONException unused3) {
                }
                esdVar3.n(l3, jSONObject3.toString());
                esdVar3.k.a(l3, o3);
                break;
            default:
                esd esdVar4 = sk9Var.c;
                lsd o4 = o();
                esdVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = esdVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put(TeXSymbolParser.TYPE_ATTR, "PLAY");
                    jSONObject4.put("mediaSessionId", esdVar4.p());
                } catch (JSONException unused4) {
                }
                esdVar4.n(l4, jSONObject4.toString());
                esdVar4.l.a(l4, o4);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cpd(sk9 sk9Var, byte b) {
        super(sk9Var, false);
        this.r = b;
        this.s = sk9Var;
    }
}
