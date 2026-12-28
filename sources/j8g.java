// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class j8g extends sfg {
    public final /* synthetic */ byte r;
    public final /* synthetic */ ai9 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j8g(ai9 ai9Var) {
        super(ai9Var, true);
        this.r = (byte) 4;
        this.s = ai9Var;
    }

    @Override // sfg
    public final void n() {
        byte b = this.r;
        ai9 ai9Var = this.s;
        switch (b) {
            case 0:
                hbg hbgVar = ai9Var.c;
                obg o = o();
                hbgVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = hbgVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "GET_STATUS");
                    o67 o67Var = hbgVar.f;
                    if (o67Var != null) {
                        jSONObject.put("mediaSessionId", o67Var.b);
                    }
                } catch (JSONException unused) {
                }
                hbgVar.n(l, jSONObject.toString());
                hbgVar.p.a(l, o);
                break;
            case 1:
                ai9Var.c.a(o(), -1, null);
                break;
            case 2:
                ai9Var.c.a(o(), 1, null);
                break;
            case 3:
                ai9Var.c.a(o(), 0, 2);
                break;
            case 4:
                hbg hbgVar2 = ai9Var.c;
                obg o2 = o();
                hbgVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = hbgVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", hbgVar2.p());
                } catch (JSONException unused2) {
                }
                hbgVar2.n(l2, jSONObject2.toString());
                hbgVar2.r.a(l2, o2);
                break;
            case 5:
                hbg hbgVar3 = ai9Var.c;
                obg o3 = o();
                hbgVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = hbgVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "PAUSE");
                    jSONObject3.put("mediaSessionId", hbgVar3.p());
                } catch (JSONException unused3) {
                }
                hbgVar3.n(l3, jSONObject3.toString());
                hbgVar3.k.a(l3, o3);
                break;
            default:
                hbg hbgVar4 = ai9Var.c;
                obg o4 = o();
                hbgVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = hbgVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put(TeXSymbolParser.TYPE_ATTR, "PLAY");
                    jSONObject4.put("mediaSessionId", hbgVar4.p());
                } catch (JSONException unused4) {
                }
                hbgVar4.n(l4, jSONObject4.toString());
                hbgVar4.l.a(l4, o4);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j8g(ai9 ai9Var, byte b) {
        super(ai9Var, false);
        this.r = b;
        this.s = ai9Var;
    }
}
