// default package

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class rfg extends mjg {
    public final /* synthetic */ byte r;
    public final /* synthetic */ sj9 s;
    public final /* synthetic */ Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rfg(sj9 sj9Var, int[] iArr) {
        super(sj9Var, true);
        this.r = (byte) 0;
        this.s = sj9Var;
        this.t = iArr;
    }

    @Override // mjg
    public final void n() {
        byte b = this.r;
        Object obj = this.t;
        sj9 sj9Var = this.s;
        switch (b) {
            case 0:
                bfg bfgVar = sj9Var.c;
                ifg o = o();
                int[] iArr = (int[]) obj;
                bfgVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = bfgVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_GET_ITEMS");
                    jSONObject.put("mediaSessionId", bfgVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                bfgVar.n(l, jSONObject.toString());
                bfgVar.s.a(l, o);
                break;
            case 1:
                bfg bfgVar2 = sj9Var.c;
                ifg o2 = o();
                z07 z07Var = (z07) obj;
                bfgVar2.getClass();
                MediaInfo mediaInfo = z07Var.a;
                r17 r17Var = z07Var.b;
                if (mediaInfo != null || r17Var != null) {
                    long[] jArr = z07Var.f;
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        MediaInfo mediaInfo2 = z07Var.a;
                        if (mediaInfo2 != null) {
                            jSONObject2.put("media", mediaInfo2.b());
                        }
                        if (r17Var != null) {
                            jSONObject2.put("queueData", r17Var.b());
                        }
                        jSONObject2.putOpt("autoplay", z07Var.c);
                        long j = z07Var.d;
                        if (j != -1) {
                            Pattern pattern = hf1.a;
                            jSONObject2.put("currentTime", j / 1000.0d);
                        }
                        jSONObject2.put("playbackRate", z07Var.e);
                        jSONObject2.putOpt("credentials", z07Var.r);
                        jSONObject2.putOpt("credentialsType", z07Var.s);
                        jSONObject2.putOpt("atvCredentials", z07Var.w);
                        jSONObject2.putOpt("atvCredentialsType", z07Var.x);
                        if (jArr != null) {
                            JSONArray jSONArray2 = new JSONArray();
                            for (int i2 = 0; i2 < jArr.length; i2++) {
                                jSONArray2.put(i2, jArr[i2]);
                            }
                            jSONObject2.put("activeTrackIds", jSONArray2);
                        }
                        jSONObject2.putOpt("customData", z07Var.n);
                        jSONObject2.put("requestId", z07Var.y);
                    } catch (JSONException e) {
                        zl6 zl6Var = z07.H;
                        Log.e(zl6Var.a, zl6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                        jSONObject2 = new JSONObject();
                    }
                    long l2 = bfgVar2.l();
                    try {
                        jSONObject2.put("requestId", l2);
                        jSONObject2.put(TeXSymbolParser.TYPE_ATTR, "LOAD");
                    } catch (JSONException unused2) {
                    }
                    bfgVar2.n(l2, jSONObject2.toString());
                    bfgVar2.j.a(l2, o2);
                    break;
                } else {
                    ej6.j("MediaInfo and MediaQueueData should not be both null");
                    break;
                }
            default:
                bfg bfgVar3 = sj9Var.c;
                ifg o3 = o();
                bfgVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = bfgVar3.l();
                long j2 = ((e47) obj).a;
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "SEEK");
                    jSONObject3.put("mediaSessionId", bfgVar3.p());
                    Pattern pattern2 = hf1.a;
                    jSONObject3.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                bfgVar3.n(l3, jSONObject3.toString());
                bfgVar3.g = Long.valueOf(j2);
                bfgVar3.m.a(l3, new uk9(bfgVar3, o3, (byte) 22));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rfg(sj9 sj9Var, Object obj, byte b) {
        super(sj9Var, false);
        this.r = b;
        this.s = sj9Var;
        this.t = obj;
    }
}
