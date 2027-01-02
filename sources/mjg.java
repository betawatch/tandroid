// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mjg extends wqg {
    public final /* synthetic */ byte r;
    public final /* synthetic */ pa9 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mjg(pa9 pa9Var) {
        super(pa9Var, true);
        this.r = (byte) 4;
        this.s = pa9Var;
    }

    @Override // wqg
    public final void n() {
        byte b = this.r;
        pa9 pa9Var = this.s;
        switch (b) {
            case 0:
                lmg lmgVar = pa9Var.c;
                smg o = o();
                lmgVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = lmgVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "GET_STATUS");
                    q17 q17Var = lmgVar.f;
                    if (q17Var != null) {
                        jSONObject.put("mediaSessionId", q17Var.b);
                    }
                } catch (JSONException unused) {
                }
                lmgVar.n(l, jSONObject.toString());
                lmgVar.p.a(l, o);
                break;
            case 1:
                pa9Var.c.a(o(), -1, null);
                break;
            case 2:
                pa9Var.c.a(o(), 1, null);
                break;
            case 3:
                pa9Var.c.a(o(), 0, 2);
                break;
            case 4:
                lmg lmgVar2 = pa9Var.c;
                smg o2 = o();
                lmgVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = lmgVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", lmgVar2.p());
                } catch (JSONException unused2) {
                }
                lmgVar2.n(l2, jSONObject2.toString());
                lmgVar2.r.a(l2, o2);
                break;
            case 5:
                lmg lmgVar3 = pa9Var.c;
                smg o3 = o();
                lmgVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = lmgVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "PAUSE");
                    jSONObject3.put("mediaSessionId", lmgVar3.p());
                } catch (JSONException unused3) {
                }
                lmgVar3.n(l3, jSONObject3.toString());
                lmgVar3.k.a(l3, o3);
                break;
            default:
                lmg lmgVar4 = pa9Var.c;
                smg o4 = o();
                lmgVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = lmgVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put(TeXSymbolParser.TYPE_ATTR, "PLAY");
                    jSONObject4.put("mediaSessionId", lmgVar4.p());
                } catch (JSONException unused4) {
                }
                lmgVar4.n(l4, jSONObject4.toString());
                lmgVar4.l.a(l4, o4);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mjg(pa9 pa9Var, byte b) {
        super(pa9Var, false);
        this.r = b;
        this.s = pa9Var;
    }
}
