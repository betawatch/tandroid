// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gpg extends wqg {
    public final /* synthetic */ byte r;
    public final /* synthetic */ double s;
    public final /* synthetic */ pa9 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gpg(pa9 pa9Var, double d, byte b) {
        super(pa9Var, false);
        this.r = b;
        this.t = pa9Var;
        this.s = d;
    }

    @Override // wqg
    public final void n() {
        byte b = this.r;
        double d = this.s;
        pa9 pa9Var = this.t;
        switch (b) {
            case 0:
                lmg lmgVar = pa9Var.c;
                smg o = o();
                lmgVar.getClass();
                if (Double.isInfinite(d) || Double.isNaN(d)) {
                    throw new IllegalArgumentException("Volume cannot be " + d);
                }
                JSONObject jSONObject = new JSONObject();
                long l = lmgVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "SET_VOLUME");
                    jSONObject.put("mediaSessionId", lmgVar.p());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("level", d);
                    jSONObject.put("volume", jSONObject2);
                } catch (JSONException unused) {
                }
                lmgVar.n(l, jSONObject.toString());
                lmgVar.n.a(l, o);
                return;
            default:
                lmg lmgVar2 = pa9Var.c;
                smg o2 = o();
                if (lmgVar2.f == null) {
                    throw new amg();
                }
                JSONObject jSONObject3 = new JSONObject();
                long l2 = lmgVar2.l();
                try {
                    jSONObject3.put("requestId", l2);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "SET_PLAYBACK_RATE");
                    jSONObject3.put("playbackRate", d);
                    c7i.i(lmgVar2.f, "mediaStatus should not be null");
                    jSONObject3.put("mediaSessionId", lmgVar2.f.b);
                } catch (JSONException unused2) {
                }
                lmgVar2.n(l2, jSONObject3.toString());
                lmgVar2.u.a(l2, o2);
                return;
        }
    }
}
