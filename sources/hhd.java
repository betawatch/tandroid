// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class hhd extends yod {
    public final /* synthetic */ byte r;
    public final /* synthetic */ ff9 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hhd(ff9 ff9Var) {
        super(ff9Var, true);
        this.r = (byte) 4;
        this.s = ff9Var;
    }

    @Override // yod
    public final void n() {
        byte b = this.r;
        ff9 ff9Var = this.s;
        switch (b) {
            case 0:
                jkd jkdVar = ff9Var.c;
                qkd o = o();
                jkdVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = jkdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "GET_STATUS");
                    h47 h47Var = jkdVar.f;
                    if (h47Var != null) {
                        jSONObject.put("mediaSessionId", h47Var.b);
                    }
                } catch (JSONException unused) {
                }
                jkdVar.n(l, jSONObject.toString());
                jkdVar.p.a(l, o);
                break;
            case 1:
                ff9Var.c.a(o(), -1, null);
                break;
            case 2:
                ff9Var.c.a(o(), 1, null);
                break;
            case 3:
                ff9Var.c.a(o(), 0, 2);
                break;
            case 4:
                jkd jkdVar2 = ff9Var.c;
                qkd o2 = o();
                jkdVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = jkdVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", jkdVar2.p());
                } catch (JSONException unused2) {
                }
                jkdVar2.n(l2, jSONObject2.toString());
                jkdVar2.r.a(l2, o2);
                break;
            case 5:
                jkd jkdVar3 = ff9Var.c;
                qkd o3 = o();
                jkdVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = jkdVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "PAUSE");
                    jSONObject3.put("mediaSessionId", jkdVar3.p());
                } catch (JSONException unused3) {
                }
                jkdVar3.n(l3, jSONObject3.toString());
                jkdVar3.k.a(l3, o3);
                break;
            default:
                jkd jkdVar4 = ff9Var.c;
                qkd o4 = o();
                jkdVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = jkdVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put(TeXSymbolParser.TYPE_ATTR, "PLAY");
                    jSONObject4.put("mediaSessionId", jkdVar4.p());
                } catch (JSONException unused4) {
                }
                jkdVar4.n(l4, jSONObject4.toString());
                jkdVar4.l.a(l4, o4);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hhd(ff9 ff9Var, byte b) {
        super(ff9Var, false);
        this.r = b;
        this.s = ff9Var;
    }
}
