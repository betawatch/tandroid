// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class gnd extends zod {
    public final /* synthetic */ byte r;
    public final /* synthetic */ double s;
    public final /* synthetic */ ff9 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gnd(ff9 ff9Var, double d, byte b) {
        super(ff9Var, false);
        this.r = b;
        this.t = ff9Var;
        this.s = d;
    }

    @Override // zod
    public final void n() {
        byte b = this.r;
        double d = this.s;
        ff9 ff9Var = this.t;
        switch (b) {
            case 0:
                kkd kkdVar = ff9Var.c;
                rkd o = o();
                kkdVar.getClass();
                if (Double.isInfinite(d) || Double.isNaN(d)) {
                    throw new IllegalArgumentException("Volume cannot be " + d);
                }
                JSONObject jSONObject = new JSONObject();
                long l = kkdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "SET_VOLUME");
                    jSONObject.put("mediaSessionId", kkdVar.p());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("level", d);
                    jSONObject.put("volume", jSONObject2);
                } catch (JSONException unused) {
                }
                kkdVar.n(l, jSONObject.toString());
                kkdVar.n.a(l, o);
                return;
            default:
                kkd kkdVar2 = ff9Var.c;
                rkd o2 = o();
                if (kkdVar2.f == null) {
                    throw new xjd();
                }
                JSONObject jSONObject3 = new JSONObject();
                long l2 = kkdVar2.l();
                try {
                    jSONObject3.put("requestId", l2);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "SET_PLAYBACK_RATE");
                    jSONObject3.put("playbackRate", d);
                    v2f.i(kkdVar2.f, "mediaStatus should not be null");
                    jSONObject3.put("mediaSessionId", kkdVar2.f.b);
                } catch (JSONException unused2) {
                }
                kkdVar2.n(l2, jSONObject3.toString());
                kkdVar2.u.a(l2, o2);
                return;
        }
    }
}
