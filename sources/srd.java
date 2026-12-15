// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class srd extends ktd {
    public final /* synthetic */ byte r;
    public final /* synthetic */ double s;
    public final /* synthetic */ xi9 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ srd(xi9 xi9Var, double d, byte b) {
        super(xi9Var, false);
        this.r = b;
        this.t = xi9Var;
        this.s = d;
    }

    @Override // ktd
    public final void n() {
        byte b = this.r;
        double d = this.s;
        xi9 xi9Var = this.t;
        switch (b) {
            case 0:
                wod wodVar = xi9Var.c;
                dpd o = o();
                wodVar.getClass();
                if (Double.isInfinite(d) || Double.isNaN(d)) {
                    throw new IllegalArgumentException("Volume cannot be " + d);
                }
                JSONObject jSONObject = new JSONObject();
                long l = wodVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "SET_VOLUME");
                    jSONObject.put("mediaSessionId", wodVar.p());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("level", d);
                    jSONObject.put("volume", jSONObject2);
                } catch (JSONException unused) {
                }
                wodVar.n(l, jSONObject.toString());
                wodVar.n.a(l, o);
                return;
            default:
                wod wodVar2 = xi9Var.c;
                dpd o2 = o();
                if (wodVar2.f == null) {
                    throw new jod();
                }
                JSONObject jSONObject3 = new JSONObject();
                long l2 = wodVar2.l();
                try {
                    jSONObject3.put("requestId", l2);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "SET_PLAYBACK_RATE");
                    jSONObject3.put("playbackRate", d);
                    n7f.i(wodVar2.f, "mediaStatus should not be null");
                    jSONObject3.put("mediaSessionId", wodVar2.f.b);
                } catch (JSONException unused2) {
                }
                wodVar2.n(l2, jSONObject3.toString());
                wodVar2.u.a(l2, o2);
                return;
        }
    }
}
