// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class kjd extends cld {
    public final /* synthetic */ byte r;
    public final /* synthetic */ double s;
    public final /* synthetic */ dc9 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kjd(dc9 dc9Var, double d, byte b) {
        super(dc9Var, false);
        this.r = b;
        this.t = dc9Var;
        this.s = d;
    }

    @Override // cld
    public final void n() {
        byte b = this.r;
        double d = this.s;
        dc9 dc9Var = this.t;
        switch (b) {
            case 0:
                ogd ogdVar = dc9Var.c;
                vgd o = o();
                ogdVar.getClass();
                if (Double.isInfinite(d) || Double.isNaN(d)) {
                    throw new IllegalArgumentException("Volume cannot be " + d);
                }
                JSONObject jSONObject = new JSONObject();
                long l = ogdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "SET_VOLUME");
                    jSONObject.put("mediaSessionId", ogdVar.p());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("level", d);
                    jSONObject.put("volume", jSONObject2);
                } catch (JSONException unused) {
                }
                ogdVar.n(l, jSONObject.toString());
                ogdVar.n.a(l, o);
                return;
            default:
                ogd ogdVar2 = dc9Var.c;
                vgd o2 = o();
                if (ogdVar2.f == null) {
                    throw new cgd();
                }
                JSONObject jSONObject3 = new JSONObject();
                long l2 = ogdVar2.l();
                try {
                    jSONObject3.put("requestId", l2);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "SET_PLAYBACK_RATE");
                    jSONObject3.put("playbackRate", d);
                    vye.i(ogdVar2.f, "mediaStatus should not be null");
                    jSONObject3.put("mediaSessionId", ogdVar2.f.b);
                } catch (JSONException unused2) {
                }
                ogdVar2.n(l2, jSONObject3.toString());
                ogdVar2.u.a(l2, o2);
                return;
        }
    }
}
