// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class lpg extends drg {
    public final /* synthetic */ byte r;
    public final /* synthetic */ double s;
    public final /* synthetic */ ie9 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lpg(ie9 ie9Var, double d, byte b) {
        super(ie9Var, false);
        this.r = b;
        this.t = ie9Var;
        this.s = d;
    }

    @Override // drg
    public final void n() {
        byte b = this.r;
        double d = this.s;
        ie9 ie9Var = this.t;
        switch (b) {
            case 0:
                qmg qmgVar = ie9Var.c;
                xmg o = o();
                qmgVar.getClass();
                if (Double.isInfinite(d) || Double.isNaN(d)) {
                    throw new IllegalArgumentException("Volume cannot be " + d);
                }
                JSONObject jSONObject = new JSONObject();
                long l = qmgVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "SET_VOLUME");
                    jSONObject.put("mediaSessionId", qmgVar.p());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("level", d);
                    jSONObject.put("volume", jSONObject2);
                } catch (JSONException unused) {
                }
                qmgVar.n(l, jSONObject.toString());
                qmgVar.n.a(l, o);
                return;
            default:
                qmg qmgVar2 = ie9Var.c;
                xmg o2 = o();
                if (qmgVar2.f == null) {
                    throw new fmg();
                }
                JSONObject jSONObject3 = new JSONObject();
                long l2 = qmgVar2.l();
                try {
                    jSONObject3.put("requestId", l2);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "SET_PLAYBACK_RATE");
                    jSONObject3.put("playbackRate", d);
                    z6i.i(qmgVar2.f, "mediaStatus should not be null");
                    jSONObject3.put("mediaSessionId", qmgVar2.f.b);
                } catch (JSONException unused2) {
                }
                qmgVar2.n(l2, jSONObject3.toString());
                qmgVar2.u.a(l2, o2);
                return;
        }
    }
}
