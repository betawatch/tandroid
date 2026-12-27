// default package

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class plf extends mpf {
    public final /* synthetic */ byte r;
    public final /* synthetic */ fr9 s;
    public final /* synthetic */ Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public plf(fr9 fr9Var, int[] iArr) {
        super(fr9Var, true);
        this.r = (byte) 0;
        this.s = fr9Var;
        this.t = iArr;
    }

    @Override // mpf
    public final void n() {
        JSONObject jSONObject;
        byte b = this.r;
        Object obj = this.t;
        fr9 fr9Var = this.s;
        boolean z = false;
        switch (b) {
            case 0:
                zkf zkfVar = fr9Var.c;
                glf o = o();
                int[] iArr = (int[]) obj;
                zkfVar.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l = zkfVar.l();
                try {
                    jSONObject2.put("requestId", l);
                    jSONObject2.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_GET_ITEMS");
                    jSONObject2.put("mediaSessionId", zkfVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject2.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                zkfVar.n(l, jSONObject2.toString());
                zkfVar.s.a(l, o);
                break;
            case 1:
                zkf zkfVar2 = fr9Var.c;
                glf o2 = o();
                q67 q67Var = (q67) obj;
                zkfVar2.getClass();
                MediaInfo mediaInfo = q67Var.a;
                h77 h77Var = q67Var.b;
                if (mediaInfo != null || h77Var != null) {
                    long[] jArr = q67Var.f;
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        MediaInfo mediaInfo2 = q67Var.a;
                        if (mediaInfo2 != null) {
                            jSONObject3.put("media", mediaInfo2.b());
                        }
                        if (h77Var != null) {
                            jSONObject3.put("queueData", h77Var.b());
                        }
                        jSONObject3.putOpt("autoplay", q67Var.c);
                        long j = q67Var.d;
                        if (j != -1) {
                            Pattern pattern = pg1.a;
                            jSONObject3.put("currentTime", j / 1000.0d);
                        }
                        jSONObject3.put("playbackRate", q67Var.e);
                        jSONObject3.putOpt("credentials", q67Var.r);
                        jSONObject3.putOpt("credentialsType", q67Var.s);
                        jSONObject3.putOpt("atvCredentials", q67Var.w);
                        jSONObject3.putOpt("atvCredentialsType", q67Var.x);
                        if (jArr != null) {
                            JSONArray jSONArray2 = new JSONArray();
                            for (int i2 = 0; i2 < jArr.length; i2++) {
                                jSONArray2.put(i2, jArr[i2]);
                            }
                            jSONObject3.put("activeTrackIds", jSONArray2);
                        }
                        jSONObject3.putOpt("customData", q67Var.n);
                        jSONObject3.put("requestId", q67Var.y);
                        jSONObject = jSONObject3;
                    } catch (JSONException e) {
                        lr6 lr6Var = q67.H;
                        Log.e(lr6Var.a, lr6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                        jSONObject = new JSONObject();
                    }
                    long l2 = zkfVar2.l();
                    try {
                        jSONObject.put("requestId", l2);
                        jSONObject.put(TeXSymbolParser.TYPE_ATTR, "LOAD");
                    } catch (JSONException unused2) {
                    }
                    zkfVar2.n(l2, jSONObject.toString());
                    zkfVar2.j.a(l2, o2);
                    break;
                } else {
                    po6.j("MediaInfo and MediaQueueData should not be both null");
                    break;
                }
            default:
                zkf zkfVar3 = fr9Var.c;
                glf o3 = o();
                zkfVar3.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l3 = zkfVar3.l();
                long j2 = ((u97) obj).a;
                try {
                    jSONObject4.put("requestId", l3);
                    jSONObject4.put(TeXSymbolParser.TYPE_ATTR, "SEEK");
                    jSONObject4.put("mediaSessionId", zkfVar3.p());
                    Pattern pattern2 = pg1.a;
                    jSONObject4.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                zkfVar3.n(l3, jSONObject4.toString());
                zkfVar3.g = Long.valueOf(j2);
                zkfVar3.m.a(l3, new l8b(zkfVar3, o3, z ? 1 : 0, (byte) 15));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ plf(fr9 fr9Var, Object obj, byte b) {
        super(fr9Var, false);
        this.r = b;
        this.s = fr9Var;
        this.t = obj;
    }
}
