// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fmf extends xnf {
    public final /* synthetic */ byte r;
    public final /* synthetic */ double s;
    public final /* synthetic */ gq9 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fmf(gq9 gq9Var, double d, byte b) {
        super(gq9Var, false);
        this.r = b;
        this.t = gq9Var;
        this.s = d;
    }

    @Override // xnf
    public final void n() {
        byte b = this.r;
        double d = this.s;
        gq9 gq9Var = this.t;
        switch (b) {
            case 0:
                kjf kjfVar = gq9Var.c;
                rjf o = o();
                kjfVar.getClass();
                if (Double.isInfinite(d) || Double.isNaN(d)) {
                    throw new IllegalArgumentException("Volume cannot be " + d);
                }
                JSONObject jSONObject = new JSONObject();
                long l = kjfVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "SET_VOLUME");
                    jSONObject.put("mediaSessionId", kjfVar.p());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("level", d);
                    jSONObject.put("volume", jSONObject2);
                } catch (JSONException unused) {
                }
                kjfVar.n(l, jSONObject.toString());
                kjfVar.n.a(l, o);
                return;
            default:
                kjf kjfVar2 = gq9Var.c;
                rjf o2 = o();
                if (kjfVar2.f == null) {
                    throw new zif();
                }
                JSONObject jSONObject3 = new JSONObject();
                long l2 = kjfVar2.l();
                try {
                    jSONObject3.put("requestId", l2);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "SET_PLAYBACK_RATE");
                    jSONObject3.put("playbackRate", d);
                    t2h.i(kjfVar2.f, "mediaStatus should not be null");
                    jSONObject3.put("mediaSessionId", kjfVar2.f.b);
                } catch (JSONException unused2) {
                }
                kjfVar2.n(l2, jSONObject3.toString());
                kjfVar2.u.a(l2, o2);
                return;
        }
    }
}
