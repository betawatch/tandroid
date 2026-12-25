// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class e3e extends w4e {
    public final /* synthetic */ byte r;
    public final /* synthetic */ double s;
    public final /* synthetic */ lq9 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e3e(lq9 lq9Var, double d, byte b) {
        super(lq9Var, false);
        this.r = b;
        this.t = lq9Var;
        this.s = d;
    }

    @Override // w4e
    public final void n() {
        byte b = this.r;
        double d = this.s;
        lq9 lq9Var = this.t;
        switch (b) {
            case 0:
                j0e j0eVar = lq9Var.c;
                q0e o = o();
                j0eVar.getClass();
                if (Double.isInfinite(d) || Double.isNaN(d)) {
                    throw new IllegalArgumentException("Volume cannot be " + d);
                }
                JSONObject jSONObject = new JSONObject();
                long l = j0eVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "SET_VOLUME");
                    jSONObject.put("mediaSessionId", j0eVar.p());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("level", d);
                    jSONObject.put("volume", jSONObject2);
                } catch (JSONException unused) {
                }
                j0eVar.n(l, jSONObject.toString());
                j0eVar.n.a(l, o);
                return;
            default:
                j0e j0eVar2 = lq9Var.c;
                q0e o2 = o();
                if (j0eVar2.f == null) {
                    throw new yzd();
                }
                JSONObject jSONObject3 = new JSONObject();
                long l2 = j0eVar2.l();
                try {
                    jSONObject3.put("requestId", l2);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "SET_PLAYBACK_RATE");
                    jSONObject3.put("playbackRate", d);
                    rjf.i(j0eVar2.f, "mediaStatus should not be null");
                    jSONObject3.put("mediaSessionId", j0eVar2.f.b);
                } catch (JSONException unused2) {
                }
                j0eVar2.n(l2, jSONObject3.toString());
                j0eVar2.u.a(l2, o2);
                return;
        }
    }
}
