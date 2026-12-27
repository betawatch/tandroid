// default package

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class akf extends xnf {
    public final /* synthetic */ byte r;
    public final /* synthetic */ gq9 s;
    public final /* synthetic */ Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akf(gq9 gq9Var, int[] iArr) {
        super(gq9Var, true);
        this.r = (byte) 0;
        this.s = gq9Var;
        this.t = iArr;
    }

    @Override // xnf
    public final void n() {
        JSONObject jSONObject;
        byte b = this.r;
        Object obj = this.t;
        gq9 gq9Var = this.s;
        boolean z = false;
        switch (b) {
            case 0:
                kjf kjfVar = gq9Var.c;
                rjf o = o();
                int[] iArr = (int[]) obj;
                kjfVar.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l = kjfVar.l();
                try {
                    jSONObject2.put("requestId", l);
                    jSONObject2.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_GET_ITEMS");
                    jSONObject2.put("mediaSessionId", kjfVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject2.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                kjfVar.n(l, jSONObject2.toString());
                kjfVar.s.a(l, o);
                break;
            case 1:
                kjf kjfVar2 = gq9Var.c;
                rjf o2 = o();
                c67 c67Var = (c67) obj;
                kjfVar2.getClass();
                MediaInfo mediaInfo = c67Var.a;
                t67 t67Var = c67Var.b;
                if (mediaInfo != null || t67Var != null) {
                    long[] jArr = c67Var.f;
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        MediaInfo mediaInfo2 = c67Var.a;
                        if (mediaInfo2 != null) {
                            jSONObject3.put("media", mediaInfo2.b());
                        }
                        if (t67Var != null) {
                            jSONObject3.put("queueData", t67Var.b());
                        }
                        jSONObject3.putOpt("autoplay", c67Var.c);
                        long j = c67Var.d;
                        if (j != -1) {
                            Pattern pattern = og1.a;
                            jSONObject3.put("currentTime", j / 1000.0d);
                        }
                        jSONObject3.put("playbackRate", c67Var.e);
                        jSONObject3.putOpt("credentials", c67Var.r);
                        jSONObject3.putOpt("credentialsType", c67Var.s);
                        jSONObject3.putOpt("atvCredentials", c67Var.w);
                        jSONObject3.putOpt("atvCredentialsType", c67Var.x);
                        if (jArr != null) {
                            JSONArray jSONArray2 = new JSONArray();
                            for (int i2 = 0; i2 < jArr.length; i2++) {
                                jSONArray2.put(i2, jArr[i2]);
                            }
                            jSONObject3.put("activeTrackIds", jSONArray2);
                        }
                        jSONObject3.putOpt("customData", c67Var.n);
                        jSONObject3.put("requestId", c67Var.y);
                        jSONObject = jSONObject3;
                    } catch (JSONException e) {
                        jr6 jr6Var = c67.H;
                        Log.e(jr6Var.a, jr6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                        jSONObject = new JSONObject();
                    }
                    long l2 = kjfVar2.l();
                    try {
                        jSONObject.put("requestId", l2);
                        jSONObject.put(TeXSymbolParser.TYPE_ATTR, "LOAD");
                    } catch (JSONException unused2) {
                    }
                    kjfVar2.n(l2, jSONObject.toString());
                    kjfVar2.j.a(l2, o2);
                    break;
                } else {
                    no6.j("MediaInfo and MediaQueueData should not be both null");
                    break;
                }
            default:
                kjf kjfVar3 = gq9Var.c;
                rjf o3 = o();
                kjfVar3.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l3 = kjfVar3.l();
                long j2 = ((g97) obj).a;
                try {
                    jSONObject4.put("requestId", l3);
                    jSONObject4.put(TeXSymbolParser.TYPE_ATTR, "SEEK");
                    jSONObject4.put("mediaSessionId", kjfVar3.p());
                    Pattern pattern2 = og1.a;
                    jSONObject4.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                kjfVar3.n(l3, jSONObject4.toString());
                kjfVar3.g = Long.valueOf(j2);
                kjfVar3.m.a(l3, new m7b(kjfVar3, o3, z ? 1 : 0, (byte) 15));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ akf(gq9 gq9Var, Object obj, byte b) {
        super(gq9Var, false);
        this.r = b;
        this.s = gq9Var;
        this.t = obj;
    }
}
