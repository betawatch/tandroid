// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class njd extends erd {
    public final /* synthetic */ byte r;
    public final /* synthetic */ ph9 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public njd(ph9 ph9Var) {
        super(ph9Var, true);
        this.r = (byte) 4;
        this.s = ph9Var;
    }

    @Override // erd
    public final void n() {
        byte b = this.r;
        ph9 ph9Var = this.s;
        switch (b) {
            case 0:
                qmd qmdVar = ph9Var.c;
                xmd o = o();
                qmdVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = qmdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "GET_STATUS");
                    p57 p57Var = qmdVar.f;
                    if (p57Var != null) {
                        jSONObject.put("mediaSessionId", p57Var.b);
                    }
                } catch (JSONException unused) {
                }
                qmdVar.n(l, jSONObject.toString());
                qmdVar.p.a(l, o);
                break;
            case 1:
                ph9Var.c.a(o(), -1, null);
                break;
            case 2:
                ph9Var.c.a(o(), 1, null);
                break;
            case 3:
                ph9Var.c.a(o(), 0, 2);
                break;
            case 4:
                qmd qmdVar2 = ph9Var.c;
                xmd o2 = o();
                qmdVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = qmdVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", qmdVar2.p());
                } catch (JSONException unused2) {
                }
                qmdVar2.n(l2, jSONObject2.toString());
                qmdVar2.r.a(l2, o2);
                break;
            case 5:
                qmd qmdVar3 = ph9Var.c;
                xmd o3 = o();
                qmdVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = qmdVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "PAUSE");
                    jSONObject3.put("mediaSessionId", qmdVar3.p());
                } catch (JSONException unused3) {
                }
                qmdVar3.n(l3, jSONObject3.toString());
                qmdVar3.k.a(l3, o3);
                break;
            default:
                qmd qmdVar4 = ph9Var.c;
                xmd o4 = o();
                qmdVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = qmdVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put(TeXSymbolParser.TYPE_ATTR, "PLAY");
                    jSONObject4.put("mediaSessionId", qmdVar4.p());
                } catch (JSONException unused4) {
                }
                qmdVar4.n(l4, jSONObject4.toString());
                qmdVar4.l.a(l4, o4);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ njd(ph9 ph9Var, byte b) {
        super(ph9Var, false);
        this.r = b;
        this.s = ph9Var;
    }
}
