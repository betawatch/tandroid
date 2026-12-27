// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class unf extends mpf {
    public final /* synthetic */ byte r;
    public final /* synthetic */ double s;
    public final /* synthetic */ fr9 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ unf(fr9 fr9Var, double d, byte b) {
        super(fr9Var, false);
        this.r = b;
        this.t = fr9Var;
        this.s = d;
    }

    @Override // mpf
    public final void n() {
        byte b = this.r;
        double d = this.s;
        fr9 fr9Var = this.t;
        switch (b) {
            case 0:
                zkf zkfVar = fr9Var.c;
                glf o = o();
                zkfVar.getClass();
                if (Double.isInfinite(d) || Double.isNaN(d)) {
                    throw new IllegalArgumentException("Volume cannot be " + d);
                }
                JSONObject jSONObject = new JSONObject();
                long l = zkfVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "SET_VOLUME");
                    jSONObject.put("mediaSessionId", zkfVar.p());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("level", d);
                    jSONObject.put("volume", jSONObject2);
                } catch (JSONException unused) {
                }
                zkfVar.n(l, jSONObject.toString());
                zkfVar.n.a(l, o);
                return;
            default:
                zkf zkfVar2 = fr9Var.c;
                glf o2 = o();
                if (zkfVar2.f == null) {
                    throw new okf();
                }
                JSONObject jSONObject3 = new JSONObject();
                long l2 = zkfVar2.l();
                try {
                    jSONObject3.put("requestId", l2);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "SET_PLAYBACK_RATE");
                    jSONObject3.put("playbackRate", d);
                    g4h.i(zkfVar2.f, "mediaStatus should not be null");
                    jSONObject3.put("mediaSessionId", zkfVar2.f.b);
                } catch (JSONException unused2) {
                }
                zkfVar2.n(l2, jSONObject3.toString());
                zkfVar2.u.a(l2, o2);
                return;
        }
    }
}
