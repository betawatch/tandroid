// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class apd extends sqd {
    public final /* synthetic */ byte r;
    public final /* synthetic */ double s;
    public final /* synthetic */ vg9 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ apd(vg9 vg9Var, double d, byte b) {
        super(vg9Var, false);
        this.r = b;
        this.t = vg9Var;
        this.s = d;
    }

    @Override // sqd
    public final void n() {
        byte b = this.r;
        double d = this.s;
        vg9 vg9Var = this.t;
        switch (b) {
            case 0:
                emd emdVar = vg9Var.c;
                lmd o = o();
                emdVar.getClass();
                if (Double.isInfinite(d) || Double.isNaN(d)) {
                    throw new IllegalArgumentException("Volume cannot be " + d);
                }
                JSONObject jSONObject = new JSONObject();
                long l = emdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "SET_VOLUME");
                    jSONObject.put("mediaSessionId", emdVar.p());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("level", d);
                    jSONObject.put("volume", jSONObject2);
                } catch (JSONException unused) {
                }
                emdVar.n(l, jSONObject.toString());
                emdVar.n.a(l, o);
                return;
            default:
                emd emdVar2 = vg9Var.c;
                lmd o2 = o();
                if (emdVar2.f == null) {
                    throw new rld();
                }
                JSONObject jSONObject3 = new JSONObject();
                long l2 = emdVar2.l();
                try {
                    jSONObject3.put("requestId", l2);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "SET_PLAYBACK_RATE");
                    jSONObject3.put("playbackRate", d);
                    r4f.i(emdVar2.f, "mediaStatus should not be null");
                    jSONObject3.put("mediaSessionId", emdVar2.f.b);
                } catch (JSONException unused2) {
                }
                emdVar2.n(l2, jSONObject3.toString());
                emdVar2.u.a(l2, o2);
                return;
        }
    }
}
