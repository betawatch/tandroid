// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class avd extends twd {
    public final /* synthetic */ byte r;
    public final /* synthetic */ double s;
    public final /* synthetic */ sk9 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ avd(sk9 sk9Var, double d, byte b) {
        super(sk9Var, false);
        this.r = b;
        this.t = sk9Var;
        this.s = d;
    }

    @Override // twd
    public final void n() {
        byte b = this.r;
        double d = this.s;
        sk9 sk9Var = this.t;
        switch (b) {
            case 0:
                esd esdVar = sk9Var.c;
                lsd o = o();
                esdVar.getClass();
                if (Double.isInfinite(d) || Double.isNaN(d)) {
                    throw new IllegalArgumentException("Volume cannot be " + d);
                }
                JSONObject jSONObject = new JSONObject();
                long l = esdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "SET_VOLUME");
                    jSONObject.put("mediaSessionId", esdVar.p());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("level", d);
                    jSONObject.put("volume", jSONObject2);
                } catch (JSONException unused) {
                }
                esdVar.n(l, jSONObject.toString());
                esdVar.n.a(l, o);
                return;
            default:
                esd esdVar2 = sk9Var.c;
                lsd o2 = o();
                if (esdVar2.f == null) {
                    throw new rrd();
                }
                JSONObject jSONObject3 = new JSONObject();
                long l2 = esdVar2.l();
                try {
                    jSONObject3.put("requestId", l2);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "SET_PLAYBACK_RATE");
                    jSONObject3.put("playbackRate", d);
                    saf.i(esdVar2.f, "mediaStatus should not be null");
                    jSONObject3.put("mediaSessionId", esdVar2.f.b);
                } catch (JSONException unused2) {
                }
                esdVar2.n(l2, jSONObject3.toString());
                esdVar2.u.a(l2, o2);
                return;
        }
    }
}
