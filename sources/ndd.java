// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ndd extends cld {
    public final /* synthetic */ byte r;
    public final /* synthetic */ dc9 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ndd(dc9 dc9Var) {
        super(dc9Var, true);
        this.r = (byte) 4;
        this.s = dc9Var;
    }

    @Override // cld
    public final void n() {
        byte b = this.r;
        dc9 dc9Var = this.s;
        switch (b) {
            case 0:
                ogd ogdVar = dc9Var.c;
                vgd o = o();
                ogdVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = ogdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "GET_STATUS");
                    n17 n17Var = ogdVar.f;
                    if (n17Var != null) {
                        jSONObject.put("mediaSessionId", n17Var.b);
                    }
                } catch (JSONException unused) {
                }
                ogdVar.n(l, jSONObject.toString());
                ogdVar.p.a(l, o);
                break;
            case 1:
                dc9Var.c.a(o(), -1, null);
                break;
            case 2:
                dc9Var.c.a(o(), 1, null);
                break;
            case 3:
                dc9Var.c.a(o(), 0, 2);
                break;
            case 4:
                ogd ogdVar2 = dc9Var.c;
                vgd o2 = o();
                ogdVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = ogdVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", ogdVar2.p());
                } catch (JSONException unused2) {
                }
                ogdVar2.n(l2, jSONObject2.toString());
                ogdVar2.r.a(l2, o2);
                break;
            case 5:
                ogd ogdVar3 = dc9Var.c;
                vgd o3 = o();
                ogdVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = ogdVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "PAUSE");
                    jSONObject3.put("mediaSessionId", ogdVar3.p());
                } catch (JSONException unused3) {
                }
                ogdVar3.n(l3, jSONObject3.toString());
                ogdVar3.k.a(l3, o3);
                break;
            default:
                ogd ogdVar4 = dc9Var.c;
                vgd o4 = o();
                ogdVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = ogdVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put(TeXSymbolParser.TYPE_ATTR, "PLAY");
                    jSONObject4.put("mediaSessionId", ogdVar4.p());
                } catch (JSONException unused4) {
                }
                ogdVar4.n(l4, jSONObject4.toString());
                ogdVar4.l.a(l4, o4);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ndd(dc9 dc9Var, byte b) {
        super(dc9Var, false);
        this.r = b;
        this.s = dc9Var;
    }
}
