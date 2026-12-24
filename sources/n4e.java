// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class n4e extends f6e {
    public final /* synthetic */ byte r;
    public final /* synthetic */ double s;
    public final /* synthetic */ lr9 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n4e(lr9 lr9Var, double d, byte b) {
        super(lr9Var, false);
        this.r = b;
        this.t = lr9Var;
        this.s = d;
    }

    @Override // f6e
    public final void n() {
        byte b = this.r;
        double d = this.s;
        lr9 lr9Var = this.t;
        switch (b) {
            case 0:
                s1e s1eVar = lr9Var.c;
                z1e o = o();
                s1eVar.getClass();
                if (Double.isInfinite(d) || Double.isNaN(d)) {
                    throw new IllegalArgumentException("Volume cannot be " + d);
                }
                JSONObject jSONObject = new JSONObject();
                long l = s1eVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "SET_VOLUME");
                    jSONObject.put("mediaSessionId", s1eVar.p());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("level", d);
                    jSONObject.put("volume", jSONObject2);
                } catch (JSONException unused) {
                }
                s1eVar.n(l, jSONObject.toString());
                s1eVar.n.a(l, o);
                return;
            default:
                s1e s1eVar2 = lr9Var.c;
                z1e o2 = o();
                if (s1eVar2.f == null) {
                    throw new h1e();
                }
                JSONObject jSONObject3 = new JSONObject();
                long l2 = s1eVar2.l();
                try {
                    jSONObject3.put("requestId", l2);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "SET_PLAYBACK_RATE");
                    jSONObject3.put("playbackRate", d);
                    zkf.i(s1eVar2.f, "mediaStatus should not be null");
                    jSONObject3.put("mediaSessionId", s1eVar2.f.b);
                } catch (JSONException unused2) {
                }
                s1eVar2.n(l2, jSONObject3.toString());
                s1eVar2.u.a(l2, o2);
                return;
        }
    }
}
