// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class gmd extends znd {
    public final /* synthetic */ byte r;
    public final /* synthetic */ double s;
    public final /* synthetic */ pe9 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gmd(pe9 pe9Var, double d, byte b) {
        super(pe9Var, false);
        this.r = b;
        this.t = pe9Var;
        this.s = d;
    }

    @Override // znd
    public final void n() {
        byte b = this.r;
        double d = this.s;
        pe9 pe9Var = this.t;
        switch (b) {
            case 0:
                kjd kjdVar = pe9Var.c;
                rjd o = o();
                kjdVar.getClass();
                if (Double.isInfinite(d) || Double.isNaN(d)) {
                    throw new IllegalArgumentException("Volume cannot be " + d);
                }
                JSONObject jSONObject = new JSONObject();
                long l = kjdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "SET_VOLUME");
                    jSONObject.put("mediaSessionId", kjdVar.p());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("level", d);
                    jSONObject.put("volume", jSONObject2);
                } catch (JSONException unused) {
                }
                kjdVar.n(l, jSONObject.toString());
                kjdVar.n.a(l, o);
                return;
            default:
                kjd kjdVar2 = pe9Var.c;
                rjd o2 = o();
                if (kjdVar2.f == null) {
                    throw new yid();
                }
                JSONObject jSONObject3 = new JSONObject();
                long l2 = kjdVar2.l();
                try {
                    jSONObject3.put("requestId", l2);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "SET_PLAYBACK_RATE");
                    jSONObject3.put("playbackRate", d);
                    x1f.i(kjdVar2.f, "mediaStatus should not be null");
                    jSONObject3.put("mediaSessionId", kjdVar2.f.b);
                } catch (JSONException unused2) {
                }
                kjdVar2.n(l2, jSONObject3.toString());
                kjdVar2.u.a(l2, o2);
                return;
        }
    }
}
