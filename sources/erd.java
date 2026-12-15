// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class erd extends wsd {
    public final /* synthetic */ byte r;
    public final /* synthetic */ double s;
    public final /* synthetic */ ri9 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ erd(ri9 ri9Var, double d, byte b) {
        super(ri9Var, false);
        this.r = b;
        this.t = ri9Var;
        this.s = d;
    }

    @Override // wsd
    public final void n() {
        byte b = this.r;
        double d = this.s;
        ri9 ri9Var = this.t;
        switch (b) {
            case 0:
                iod iodVar = ri9Var.c;
                pod o = o();
                iodVar.getClass();
                if (Double.isInfinite(d) || Double.isNaN(d)) {
                    throw new IllegalArgumentException("Volume cannot be " + d);
                }
                JSONObject jSONObject = new JSONObject();
                long l = iodVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "SET_VOLUME");
                    jSONObject.put("mediaSessionId", iodVar.p());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("level", d);
                    jSONObject.put("volume", jSONObject2);
                } catch (JSONException unused) {
                }
                iodVar.n(l, jSONObject.toString());
                iodVar.n.a(l, o);
                return;
            default:
                iod iodVar2 = ri9Var.c;
                pod o2 = o();
                if (iodVar2.f == null) {
                    throw new wnd();
                }
                JSONObject jSONObject3 = new JSONObject();
                long l2 = iodVar2.l();
                try {
                    jSONObject3.put("requestId", l2);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "SET_PLAYBACK_RATE");
                    jSONObject3.put("playbackRate", d);
                    z6f.i(iodVar2.f, "mediaStatus should not be null");
                    jSONObject3.put("mediaSessionId", iodVar2.f.b);
                } catch (JSONException unused2) {
                }
                iodVar2.n(l2, jSONObject3.toString());
                iodVar2.u.a(l2, o2);
                return;
        }
    }
}
