// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class qrd extends itd {
    public final /* synthetic */ byte r;
    public final /* synthetic */ double s;
    public final /* synthetic */ vi9 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qrd(vi9 vi9Var, double d, byte b) {
        super(vi9Var, false);
        this.r = b;
        this.t = vi9Var;
        this.s = d;
    }

    @Override // itd
    public final void n() {
        byte b = this.r;
        double d = this.s;
        vi9 vi9Var = this.t;
        switch (b) {
            case 0:
                uod uodVar = vi9Var.c;
                bpd o = o();
                uodVar.getClass();
                if (Double.isInfinite(d) || Double.isNaN(d)) {
                    throw new IllegalArgumentException("Volume cannot be " + d);
                }
                JSONObject jSONObject = new JSONObject();
                long l = uodVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "SET_VOLUME");
                    jSONObject.put("mediaSessionId", uodVar.p());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("level", d);
                    jSONObject.put("volume", jSONObject2);
                } catch (JSONException unused) {
                }
                uodVar.n(l, jSONObject.toString());
                uodVar.n.a(l, o);
                return;
            default:
                uod uodVar2 = vi9Var.c;
                bpd o2 = o();
                if (uodVar2.f == null) {
                    throw new hod();
                }
                JSONObject jSONObject3 = new JSONObject();
                long l2 = uodVar2.l();
                try {
                    jSONObject3.put("requestId", l2);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "SET_PLAYBACK_RATE");
                    jSONObject3.put("playbackRate", d);
                    l7f.i(uodVar2.f, "mediaStatus should not be null");
                    jSONObject3.put("mediaSessionId", uodVar2.f.b);
                } catch (JSONException unused2) {
                }
                uodVar2.n(l2, jSONObject3.toString());
                uodVar2.u.a(l2, o2);
                return;
        }
    }
}
