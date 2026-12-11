// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class mpd extends erd {
    public final /* synthetic */ byte r;
    public final /* synthetic */ double s;
    public final /* synthetic */ ph9 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mpd(ph9 ph9Var, double d, byte b) {
        super(ph9Var, false);
        this.r = b;
        this.t = ph9Var;
        this.s = d;
    }

    @Override // erd
    public final void n() {
        byte b = this.r;
        double d = this.s;
        ph9 ph9Var = this.t;
        switch (b) {
            case 0:
                qmd qmdVar = ph9Var.c;
                xmd o = o();
                qmdVar.getClass();
                if (Double.isInfinite(d) || Double.isNaN(d)) {
                    throw new IllegalArgumentException("Volume cannot be " + d);
                }
                JSONObject jSONObject = new JSONObject();
                long l = qmdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "SET_VOLUME");
                    jSONObject.put("mediaSessionId", qmdVar.p());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("level", d);
                    jSONObject.put("volume", jSONObject2);
                } catch (JSONException unused) {
                }
                qmdVar.n(l, jSONObject.toString());
                qmdVar.n.a(l, o);
                return;
            default:
                qmd qmdVar2 = ph9Var.c;
                xmd o2 = o();
                if (qmdVar2.f == null) {
                    throw new dmd();
                }
                JSONObject jSONObject3 = new JSONObject();
                long l2 = qmdVar2.l();
                try {
                    jSONObject3.put("requestId", l2);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "SET_PLAYBACK_RATE");
                    jSONObject3.put("playbackRate", d);
                    f5f.i(qmdVar2.f, "mediaStatus should not be null");
                    jSONObject3.put("mediaSessionId", qmdVar2.f.b);
                } catch (JSONException unused2) {
                }
                qmdVar2.n(l2, jSONObject3.toString());
                qmdVar2.u.a(l2, o2);
                return;
        }
    }
}
