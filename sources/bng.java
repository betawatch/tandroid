// default package

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bng extends wqg {
    public final /* synthetic */ byte r;
    public final /* synthetic */ pa9 s;
    public final /* synthetic */ Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bng(pa9 pa9Var, int[] iArr) {
        super(pa9Var, true);
        this.r = (byte) 0;
        this.s = pa9Var;
        this.t = iArr;
    }

    @Override // wqg
    public final void n() {
        byte b = this.r;
        Object obj = this.t;
        pa9 pa9Var = this.s;
        switch (b) {
            case 0:
                lmg lmgVar = pa9Var.c;
                smg o = o();
                int[] iArr = (int[]) obj;
                lmgVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = lmgVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_GET_ITEMS");
                    jSONObject.put("mediaSessionId", lmgVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                lmgVar.n(l, jSONObject.toString());
                lmgVar.s.a(l, o);
                break;
            case 1:
                lmg lmgVar2 = pa9Var.c;
                smg o2 = o();
                uu6 uu6Var = (uu6) obj;
                lmgVar2.getClass();
                MediaInfo mediaInfo = uu6Var.a;
                mv6 mv6Var = uu6Var.b;
                if (mediaInfo != null || mv6Var != null) {
                    long[] jArr = uu6Var.f;
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        MediaInfo mediaInfo2 = uu6Var.a;
                        if (mediaInfo2 != null) {
                            jSONObject2.put("media", mediaInfo2.b());
                        }
                        if (mv6Var != null) {
                            jSONObject2.put("queueData", mv6Var.b());
                        }
                        jSONObject2.putOpt("autoplay", uu6Var.c);
                        long j = uu6Var.d;
                        if (j != -1) {
                            Pattern pattern = me1.a;
                            jSONObject2.put("currentTime", j / 1000.0d);
                        }
                        jSONObject2.put("playbackRate", uu6Var.e);
                        jSONObject2.putOpt("credentials", uu6Var.r);
                        jSONObject2.putOpt("credentialsType", uu6Var.s);
                        jSONObject2.putOpt("atvCredentials", uu6Var.w);
                        jSONObject2.putOpt("atvCredentialsType", uu6Var.x);
                        if (jArr != null) {
                            JSONArray jSONArray2 = new JSONArray();
                            for (int i2 = 0; i2 < jArr.length; i2++) {
                                jSONArray2.put(i2, jArr[i2]);
                            }
                            jSONObject2.put("activeTrackIds", jSONArray2);
                        }
                        jSONObject2.putOpt("customData", uu6Var.n);
                        jSONObject2.put("requestId", uu6Var.y);
                    } catch (JSONException e) {
                        dg6 dg6Var = uu6.H;
                        Log.e(dg6Var.a, dg6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                        jSONObject2 = new JSONObject();
                    }
                    long l2 = lmgVar2.l();
                    try {
                        jSONObject2.put("requestId", l2);
                        jSONObject2.put(TeXSymbolParser.TYPE_ATTR, "LOAD");
                    } catch (JSONException unused2) {
                    }
                    lmgVar2.n(l2, jSONObject2.toString());
                    lmgVar2.j.a(l2, o2);
                    break;
                } else {
                    ld6.l("MediaInfo and MediaQueueData should not be both null");
                    break;
                }
            default:
                lmg lmgVar3 = pa9Var.c;
                smg o3 = o();
                lmgVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = lmgVar3.l();
                long j2 = ((zx6) obj).a;
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "SEEK");
                    jSONObject3.put("mediaSessionId", lmgVar3.p());
                    Pattern pattern2 = me1.a;
                    jSONObject3.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                lmgVar3.n(l3, jSONObject3.toString());
                lmgVar3.g = Long.valueOf(j2);
                lmgVar3.m.a(l3, new ubg(lmgVar3, o3, (byte) 5));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bng(pa9 pa9Var, Object obj, byte b) {
        super(pa9Var, false);
        this.r = b;
        this.s = pa9Var;
        this.t = obj;
    }
}
