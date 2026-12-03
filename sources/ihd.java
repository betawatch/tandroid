// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ihd extends zod {
    public final /* synthetic */ byte r;
    public final /* synthetic */ ff9 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ihd(ff9 ff9Var) {
        super(ff9Var, true);
        this.r = (byte) 4;
        this.s = ff9Var;
    }

    @Override // zod
    public final void n() {
        byte b = this.r;
        ff9 ff9Var = this.s;
        switch (b) {
            case 0:
                kkd kkdVar = ff9Var.c;
                rkd o = o();
                kkdVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = kkdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "GET_STATUS");
                    g47 g47Var = kkdVar.f;
                    if (g47Var != null) {
                        jSONObject.put("mediaSessionId", g47Var.b);
                    }
                } catch (JSONException unused) {
                }
                kkdVar.n(l, jSONObject.toString());
                kkdVar.p.a(l, o);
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
                kkd kkdVar2 = ff9Var.c;
                rkd o2 = o();
                kkdVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = kkdVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", kkdVar2.p());
                } catch (JSONException unused2) {
                }
                kkdVar2.n(l2, jSONObject2.toString());
                kkdVar2.r.a(l2, o2);
                break;
            case 5:
                kkd kkdVar3 = ff9Var.c;
                rkd o3 = o();
                kkdVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = kkdVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "PAUSE");
                    jSONObject3.put("mediaSessionId", kkdVar3.p());
                } catch (JSONException unused3) {
                }
                kkdVar3.n(l3, jSONObject3.toString());
                kkdVar3.k.a(l3, o3);
                break;
            default:
                kkd kkdVar4 = ff9Var.c;
                rkd o4 = o();
                kkdVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = kkdVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put(TeXSymbolParser.TYPE_ATTR, "PLAY");
                    jSONObject4.put("mediaSessionId", kkdVar4.p());
                } catch (JSONException unused4) {
                }
                kkdVar4.n(l4, jSONObject4.toString());
                kkdVar4.l.a(l4, o4);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ihd(ff9 ff9Var, byte b) {
        super(ff9Var, false);
        this.r = b;
        this.s = ff9Var;
    }
}
