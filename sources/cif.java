// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class cif extends mpf {
    public final /* synthetic */ byte r;
    public final /* synthetic */ fr9 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cif(fr9 fr9Var) {
        super(fr9Var, true);
        this.r = (byte) 4;
        this.s = fr9Var;
    }

    @Override // mpf
    public final void n() {
        byte b = this.r;
        fr9 fr9Var = this.s;
        switch (b) {
            case 0:
                zkf zkfVar = fr9Var.c;
                glf o = o();
                zkfVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = zkfVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "GET_STATUS");
                    ld7 ld7Var = zkfVar.f;
                    if (ld7Var != null) {
                        jSONObject.put("mediaSessionId", ld7Var.b);
                    }
                } catch (JSONException unused) {
                }
                zkfVar.n(l, jSONObject.toString());
                zkfVar.p.a(l, o);
                break;
            case 1:
                fr9Var.c.a(o(), -1, null);
                break;
            case 2:
                fr9Var.c.a(o(), 1, null);
                break;
            case 3:
                fr9Var.c.a(o(), 0, 2);
                break;
            case 4:
                zkf zkfVar2 = fr9Var.c;
                glf o2 = o();
                zkfVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = zkfVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", zkfVar2.p());
                } catch (JSONException unused2) {
                }
                zkfVar2.n(l2, jSONObject2.toString());
                zkfVar2.r.a(l2, o2);
                break;
            case 5:
                zkf zkfVar3 = fr9Var.c;
                glf o3 = o();
                zkfVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = zkfVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "PAUSE");
                    jSONObject3.put("mediaSessionId", zkfVar3.p());
                } catch (JSONException unused3) {
                }
                zkfVar3.n(l3, jSONObject3.toString());
                zkfVar3.k.a(l3, o3);
                break;
            default:
                zkf zkfVar4 = fr9Var.c;
                glf o4 = o();
                zkfVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = zkfVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put(TeXSymbolParser.TYPE_ATTR, "PLAY");
                    jSONObject4.put("mediaSessionId", zkfVar4.p());
                } catch (JSONException unused4) {
                }
                zkfVar4.n(l4, jSONObject4.toString());
                zkfVar4.l.a(l4, o4);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cif(fr9 fr9Var, byte b) {
        super(fr9Var, false);
        this.r = b;
        this.s = fr9Var;
    }
}
