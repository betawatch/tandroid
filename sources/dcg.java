// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dcg extends mjg {
    public final /* synthetic */ byte r;
    public final /* synthetic */ sj9 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dcg(sj9 sj9Var) {
        super(sj9Var, true);
        this.r = (byte) 4;
        this.s = sj9Var;
    }

    @Override // mjg
    public final void n() {
        byte b = this.r;
        sj9 sj9Var = this.s;
        switch (b) {
            case 0:
                bfg bfgVar = sj9Var.c;
                ifg o = o();
                bfgVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = bfgVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "GET_STATUS");
                    v77 v77Var = bfgVar.f;
                    if (v77Var != null) {
                        jSONObject.put("mediaSessionId", v77Var.b);
                    }
                } catch (JSONException unused) {
                }
                bfgVar.n(l, jSONObject.toString());
                bfgVar.p.a(l, o);
                break;
            case 1:
                sj9Var.c.a(o(), -1, null);
                break;
            case 2:
                sj9Var.c.a(o(), 1, null);
                break;
            case 3:
                sj9Var.c.a(o(), 0, 2);
                break;
            case 4:
                bfg bfgVar2 = sj9Var.c;
                ifg o2 = o();
                bfgVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = bfgVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", bfgVar2.p());
                } catch (JSONException unused2) {
                }
                bfgVar2.n(l2, jSONObject2.toString());
                bfgVar2.r.a(l2, o2);
                break;
            case 5:
                bfg bfgVar3 = sj9Var.c;
                ifg o3 = o();
                bfgVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = bfgVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "PAUSE");
                    jSONObject3.put("mediaSessionId", bfgVar3.p());
                } catch (JSONException unused3) {
                }
                bfgVar3.n(l3, jSONObject3.toString());
                bfgVar3.k.a(l3, o3);
                break;
            default:
                bfg bfgVar4 = sj9Var.c;
                ifg o4 = o();
                bfgVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = bfgVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put(TeXSymbolParser.TYPE_ATTR, "PLAY");
                    jSONObject4.put("mediaSessionId", bfgVar4.p());
                } catch (JSONException unused4) {
                }
                bfgVar4.n(l4, jSONObject4.toString());
                bfgVar4.l.a(l4, o4);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dcg(sj9 sj9Var, byte b) {
        super(sj9Var, false);
        this.r = b;
        this.s = sj9Var;
    }
}
