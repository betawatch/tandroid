// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class cjd extends sqd {
    public final /* synthetic */ byte r;
    public final /* synthetic */ vg9 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cjd(vg9 vg9Var) {
        super(vg9Var, true);
        this.r = (byte) 4;
        this.s = vg9Var;
    }

    @Override // sqd
    public final void n() {
        byte b = this.r;
        vg9 vg9Var = this.s;
        switch (b) {
            case 0:
                emd emdVar = vg9Var.c;
                lmd o = o();
                emdVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = emdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "GET_STATUS");
                    x47 x47Var = emdVar.f;
                    if (x47Var != null) {
                        jSONObject.put("mediaSessionId", x47Var.b);
                    }
                } catch (JSONException unused) {
                }
                emdVar.n(l, jSONObject.toString());
                emdVar.p.a(l, o);
                break;
            case 1:
                vg9Var.c.a(o(), -1, null);
                break;
            case 2:
                vg9Var.c.a(o(), 1, null);
                break;
            case 3:
                vg9Var.c.a(o(), 0, 2);
                break;
            case 4:
                emd emdVar2 = vg9Var.c;
                lmd o2 = o();
                emdVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = emdVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", emdVar2.p());
                } catch (JSONException unused2) {
                }
                emdVar2.n(l2, jSONObject2.toString());
                emdVar2.r.a(l2, o2);
                break;
            case 5:
                emd emdVar3 = vg9Var.c;
                lmd o3 = o();
                emdVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = emdVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "PAUSE");
                    jSONObject3.put("mediaSessionId", emdVar3.p());
                } catch (JSONException unused3) {
                }
                emdVar3.n(l3, jSONObject3.toString());
                emdVar3.k.a(l3, o3);
                break;
            default:
                emd emdVar4 = vg9Var.c;
                lmd o4 = o();
                emdVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = emdVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put(TeXSymbolParser.TYPE_ATTR, "PLAY");
                    jSONObject4.put("mediaSessionId", emdVar4.p());
                } catch (JSONException unused4) {
                }
                emdVar4.n(l4, jSONObject4.toString());
                emdVar4.l.a(l4, o4);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cjd(vg9 vg9Var, byte b) {
        super(vg9Var, false);
        this.r = b;
        this.s = vg9Var;
    }
}
