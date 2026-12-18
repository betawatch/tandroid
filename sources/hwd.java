// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class hwd extends q3e {
    public final /* synthetic */ byte r;
    public final /* synthetic */ tp9 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hwd(tp9 tp9Var) {
        super(tp9Var, true);
        this.r = (byte) 4;
        this.s = tp9Var;
    }

    @Override // q3e
    public final void n() {
        byte b = this.r;
        tp9 tp9Var = this.s;
        switch (b) {
            case 0:
                ezd ezdVar = tp9Var.c;
                lzd o = o();
                ezdVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = ezdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "GET_STATUS");
                    gc7 gc7Var = ezdVar.f;
                    if (gc7Var != null) {
                        jSONObject.put("mediaSessionId", gc7Var.b);
                    }
                } catch (JSONException unused) {
                }
                ezdVar.n(l, jSONObject.toString());
                ezdVar.p.a(l, o);
                break;
            case 1:
                tp9Var.c.a(o(), -1, null);
                break;
            case 2:
                tp9Var.c.a(o(), 1, null);
                break;
            case 3:
                tp9Var.c.a(o(), 0, 2);
                break;
            case 4:
                ezd ezdVar2 = tp9Var.c;
                lzd o2 = o();
                ezdVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = ezdVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", ezdVar2.p());
                } catch (JSONException unused2) {
                }
                ezdVar2.n(l2, jSONObject2.toString());
                ezdVar2.r.a(l2, o2);
                break;
            case 5:
                ezd ezdVar3 = tp9Var.c;
                lzd o3 = o();
                ezdVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = ezdVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "PAUSE");
                    jSONObject3.put("mediaSessionId", ezdVar3.p());
                } catch (JSONException unused3) {
                }
                ezdVar3.n(l3, jSONObject3.toString());
                ezdVar3.k.a(l3, o3);
                break;
            default:
                ezd ezdVar4 = tp9Var.c;
                lzd o4 = o();
                ezdVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = ezdVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put(TeXSymbolParser.TYPE_ATTR, "PLAY");
                    jSONObject4.put("mediaSessionId", ezdVar4.p());
                } catch (JSONException unused4) {
                }
                ezdVar4.n(l4, jSONObject4.toString());
                ezdVar4.l.a(l4, o4);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hwd(tp9 tp9Var, byte b) {
        super(tp9Var, false);
        this.r = b;
        this.s = tp9Var;
    }
}
