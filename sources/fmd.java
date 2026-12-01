// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class fmd extends ynd {
    public final /* synthetic */ byte r;
    public final /* synthetic */ double s;
    public final /* synthetic */ oe9 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fmd(oe9 oe9Var, double d, byte b) {
        super(oe9Var, false);
        this.r = b;
        this.t = oe9Var;
        this.s = d;
    }

    @Override // ynd
    public final void n() {
        byte b = this.r;
        double d = this.s;
        oe9 oe9Var = this.t;
        switch (b) {
            case 0:
                jjd jjdVar = oe9Var.c;
                qjd o = o();
                jjdVar.getClass();
                if (Double.isInfinite(d) || Double.isNaN(d)) {
                    throw new IllegalArgumentException("Volume cannot be " + d);
                }
                JSONObject jSONObject = new JSONObject();
                long l = jjdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "SET_VOLUME");
                    jSONObject.put("mediaSessionId", jjdVar.p());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("level", d);
                    jSONObject.put("volume", jSONObject2);
                } catch (JSONException unused) {
                }
                jjdVar.n(l, jSONObject.toString());
                jjdVar.n.a(l, o);
                return;
            default:
                jjd jjdVar2 = oe9Var.c;
                qjd o2 = o();
                if (jjdVar2.f == null) {
                    throw new xid();
                }
                JSONObject jSONObject3 = new JSONObject();
                long l2 = jjdVar2.l();
                try {
                    jSONObject3.put("requestId", l2);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "SET_PLAYBACK_RATE");
                    jSONObject3.put("playbackRate", d);
                    w1f.i(jjdVar2.f, "mediaStatus should not be null");
                    jSONObject3.put("mediaSessionId", jjdVar2.f.b);
                } catch (JSONException unused2) {
                }
                jjdVar2.n(l2, jSONObject3.toString());
                jjdVar2.u.a(l2, o2);
                return;
        }
    }
}
