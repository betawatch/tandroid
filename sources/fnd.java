// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class fnd extends yod {
    public final /* synthetic */ byte r;
    public final /* synthetic */ double s;
    public final /* synthetic */ ff9 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fnd(ff9 ff9Var, double d, byte b) {
        super(ff9Var, false);
        this.r = b;
        this.t = ff9Var;
        this.s = d;
    }

    @Override // yod
    public final void n() {
        byte b = this.r;
        double d = this.s;
        ff9 ff9Var = this.t;
        switch (b) {
            case 0:
                jkd jkdVar = ff9Var.c;
                qkd o = o();
                jkdVar.getClass();
                if (Double.isInfinite(d) || Double.isNaN(d)) {
                    throw new IllegalArgumentException("Volume cannot be " + d);
                }
                JSONObject jSONObject = new JSONObject();
                long l = jkdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "SET_VOLUME");
                    jSONObject.put("mediaSessionId", jkdVar.p());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("level", d);
                    jSONObject.put("volume", jSONObject2);
                } catch (JSONException unused) {
                }
                jkdVar.n(l, jSONObject.toString());
                jkdVar.n.a(l, o);
                return;
            default:
                jkd jkdVar2 = ff9Var.c;
                qkd o2 = o();
                if (jkdVar2.f == null) {
                    throw new wjd();
                }
                JSONObject jSONObject3 = new JSONObject();
                long l2 = jkdVar2.l();
                try {
                    jSONObject3.put("requestId", l2);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "SET_PLAYBACK_RATE");
                    jSONObject3.put("playbackRate", d);
                    u2f.i(jkdVar2.f, "mediaStatus should not be null");
                    jSONObject3.put("mediaSessionId", jkdVar2.f.b);
                } catch (JSONException unused2) {
                }
                jkdVar2.n(l2, jSONObject3.toString());
                jkdVar2.u.a(l2, o2);
                return;
        }
    }
}
