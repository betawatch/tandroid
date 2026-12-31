// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class sjg extends drg {
    public final /* synthetic */ byte r;
    public final /* synthetic */ ie9 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sjg(ie9 ie9Var) {
        super(ie9Var, true);
        this.r = (byte) 4;
        this.s = ie9Var;
    }

    @Override // drg
    public final void n() {
        byte b = this.r;
        ie9 ie9Var = this.s;
        switch (b) {
            case 0:
                qmg qmgVar = ie9Var.c;
                xmg o = o();
                qmgVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = qmgVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "GET_STATUS");
                    y37 y37Var = qmgVar.f;
                    if (y37Var != null) {
                        jSONObject.put("mediaSessionId", y37Var.b);
                    }
                } catch (JSONException unused) {
                }
                qmgVar.n(l, jSONObject.toString());
                qmgVar.p.a(l, o);
                break;
            case 1:
                ie9Var.c.a(o(), -1, null);
                break;
            case 2:
                ie9Var.c.a(o(), 1, null);
                break;
            case 3:
                ie9Var.c.a(o(), 0, 2);
                break;
            case 4:
                qmg qmgVar2 = ie9Var.c;
                xmg o2 = o();
                qmgVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = qmgVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", qmgVar2.p());
                } catch (JSONException unused2) {
                }
                qmgVar2.n(l2, jSONObject2.toString());
                qmgVar2.r.a(l2, o2);
                break;
            case 5:
                qmg qmgVar3 = ie9Var.c;
                xmg o3 = o();
                qmgVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = qmgVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "PAUSE");
                    jSONObject3.put("mediaSessionId", qmgVar3.p());
                } catch (JSONException unused3) {
                }
                qmgVar3.n(l3, jSONObject3.toString());
                qmgVar3.k.a(l3, o3);
                break;
            default:
                qmg qmgVar4 = ie9Var.c;
                xmg o4 = o();
                qmgVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = qmgVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put(TeXSymbolParser.TYPE_ATTR, "PLAY");
                    jSONObject4.put("mediaSessionId", qmgVar4.p());
                } catch (JSONException unused4) {
                }
                qmgVar4.n(l4, jSONObject4.toString());
                qmgVar4.l.a(l4, o4);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sjg(ie9 ie9Var, byte b) {
        super(ie9Var, false);
        this.r = b;
        this.s = ie9Var;
    }
}
