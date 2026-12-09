// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class tpd extends lrd {
    public final /* synthetic */ byte r;
    public final /* synthetic */ double s;
    public final /* synthetic */ yh9 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tpd(yh9 yh9Var, double d, byte b) {
        super(yh9Var, false);
        this.r = b;
        this.t = yh9Var;
        this.s = d;
    }

    @Override // lrd
    public final void n() {
        byte b = this.r;
        double d = this.s;
        yh9 yh9Var = this.t;
        switch (b) {
            case 0:
                xmd xmdVar = yh9Var.c;
                end o = o();
                xmdVar.getClass();
                if (Double.isInfinite(d) || Double.isNaN(d)) {
                    throw new IllegalArgumentException("Volume cannot be " + d);
                }
                JSONObject jSONObject = new JSONObject();
                long l = xmdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "SET_VOLUME");
                    jSONObject.put("mediaSessionId", xmdVar.p());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("level", d);
                    jSONObject.put("volume", jSONObject2);
                } catch (JSONException unused) {
                }
                xmdVar.n(l, jSONObject.toString());
                xmdVar.n.a(l, o);
                return;
            default:
                xmd xmdVar2 = yh9Var.c;
                end o2 = o();
                if (xmdVar2.f == null) {
                    throw new kmd();
                }
                JSONObject jSONObject3 = new JSONObject();
                long l2 = xmdVar2.l();
                try {
                    jSONObject3.put("requestId", l2);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "SET_PLAYBACK_RATE");
                    jSONObject3.put("playbackRate", d);
                    o5f.i(xmdVar2.f, "mediaStatus should not be null");
                    jSONObject3.put("mediaSessionId", xmdVar2.f.b);
                } catch (JSONException unused2) {
                }
                xmdVar2.n(l2, jSONObject3.toString());
                xmdVar2.u.a(l2, o2);
                return;
        }
    }
}
