// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ceg extends sfg {
    public final /* synthetic */ byte r;
    public final /* synthetic */ double s;
    public final /* synthetic */ ai9 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ceg(ai9 ai9Var, double d, byte b) {
        super(ai9Var, false);
        this.r = b;
        this.t = ai9Var;
        this.s = d;
    }

    @Override // sfg
    public final void n() {
        byte b = this.r;
        double d = this.s;
        ai9 ai9Var = this.t;
        switch (b) {
            case 0:
                hbg hbgVar = ai9Var.c;
                obg o = o();
                hbgVar.getClass();
                if (Double.isInfinite(d) || Double.isNaN(d)) {
                    throw new IllegalArgumentException("Volume cannot be " + d);
                }
                JSONObject jSONObject = new JSONObject();
                long l = hbgVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "SET_VOLUME");
                    jSONObject.put("mediaSessionId", hbgVar.p());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("level", d);
                    jSONObject.put("volume", jSONObject2);
                } catch (JSONException unused) {
                }
                hbgVar.n(l, jSONObject.toString());
                hbgVar.n.a(l, o);
                return;
            default:
                hbg hbgVar2 = ai9Var.c;
                obg o2 = o();
                if (hbgVar2.f == null) {
                    throw new vag();
                }
                JSONObject jSONObject3 = new JSONObject();
                long l2 = hbgVar2.l();
                try {
                    jSONObject3.put("requestId", l2);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "SET_PLAYBACK_RATE");
                    jSONObject3.put("playbackRate", d);
                    dvh.i(hbgVar2.f, "mediaStatus should not be null");
                    jSONObject3.put("mediaSessionId", hbgVar2.f.b);
                } catch (JSONException unused2) {
                }
                hbgVar2.n(l2, jSONObject3.toString());
                hbgVar2.u.a(l2, o2);
                return;
        }
    }
}
