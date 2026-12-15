// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ord extends gtd {
    public final /* synthetic */ byte r;
    public final /* synthetic */ double s;
    public final /* synthetic */ ui9 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ord(ui9 ui9Var, double d, byte b) {
        super(ui9Var, false);
        this.r = b;
        this.t = ui9Var;
        this.s = d;
    }

    @Override // gtd
    public final void n() {
        byte b = this.r;
        double d = this.s;
        ui9 ui9Var = this.t;
        switch (b) {
            case 0:
                sod sodVar = ui9Var.c;
                zod o = o();
                sodVar.getClass();
                if (Double.isInfinite(d) || Double.isNaN(d)) {
                    throw new IllegalArgumentException("Volume cannot be " + d);
                }
                JSONObject jSONObject = new JSONObject();
                long l = sodVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "SET_VOLUME");
                    jSONObject.put("mediaSessionId", sodVar.p());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("level", d);
                    jSONObject.put("volume", jSONObject2);
                } catch (JSONException unused) {
                }
                sodVar.n(l, jSONObject.toString());
                sodVar.n.a(l, o);
                return;
            default:
                sod sodVar2 = ui9Var.c;
                zod o2 = o();
                if (sodVar2.f == null) {
                    throw new fod();
                }
                JSONObject jSONObject3 = new JSONObject();
                long l2 = sodVar2.l();
                try {
                    jSONObject3.put("requestId", l2);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "SET_PLAYBACK_RATE");
                    jSONObject3.put("playbackRate", d);
                    j7f.i(sodVar2.f, "mediaStatus should not be null");
                    jSONObject3.put("mediaSessionId", sodVar2.f.b);
                } catch (JSONException unused2) {
                }
                sodVar2.n(l2, jSONObject3.toString());
                sodVar2.u.a(l2, o2);
                return;
        }
    }
}
