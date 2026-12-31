// default package

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gng extends drg {
    public final /* synthetic */ byte r;
    public final /* synthetic */ ie9 s;
    public final /* synthetic */ Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gng(ie9 ie9Var, int[] iArr) {
        super(ie9Var, true);
        this.r = (byte) 0;
        this.s = ie9Var;
        this.t = iArr;
    }

    @Override // drg
    public final void n() {
        JSONObject jSONObject;
        byte b = this.r;
        Object obj = this.t;
        ie9 ie9Var = this.s;
        boolean z = false;
        switch (b) {
            case 0:
                qmg qmgVar = ie9Var.c;
                xmg o = o();
                int[] iArr = (int[]) obj;
                qmgVar.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l = qmgVar.l();
                try {
                    jSONObject2.put("requestId", l);
                    jSONObject2.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_GET_ITEMS");
                    jSONObject2.put("mediaSessionId", qmgVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject2.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                qmgVar.n(l, jSONObject2.toString());
                qmgVar.s.a(l, o);
                break;
            case 1:
                qmg qmgVar2 = ie9Var.c;
                xmg o2 = o();
                bx6 bx6Var = (bx6) obj;
                qmgVar2.getClass();
                MediaInfo mediaInfo = bx6Var.a;
                ux6 ux6Var = bx6Var.b;
                if (mediaInfo != null || ux6Var != null) {
                    long[] jArr = bx6Var.f;
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        MediaInfo mediaInfo2 = bx6Var.a;
                        if (mediaInfo2 != null) {
                            jSONObject3.put("media", mediaInfo2.b());
                        }
                        if (ux6Var != null) {
                            jSONObject3.put("queueData", ux6Var.b());
                        }
                        jSONObject3.putOpt("autoplay", bx6Var.c);
                        long j = bx6Var.d;
                        if (j != -1) {
                            Pattern pattern = se1.a;
                            jSONObject3.put("currentTime", j / 1000.0d);
                        }
                        jSONObject3.put("playbackRate", bx6Var.e);
                        jSONObject3.putOpt("credentials", bx6Var.r);
                        jSONObject3.putOpt("credentialsType", bx6Var.s);
                        jSONObject3.putOpt("atvCredentials", bx6Var.w);
                        jSONObject3.putOpt("atvCredentialsType", bx6Var.x);
                        if (jArr != null) {
                            JSONArray jSONArray2 = new JSONArray();
                            for (int i2 = 0; i2 < jArr.length; i2++) {
                                jSONArray2.put(i2, jArr[i2]);
                            }
                            jSONObject3.put("activeTrackIds", jSONArray2);
                        }
                        jSONObject3.putOpt("customData", bx6Var.n);
                        jSONObject3.put("requestId", bx6Var.y);
                        jSONObject = jSONObject3;
                    } catch (JSONException e) {
                        ii6 ii6Var = bx6.H;
                        Log.e(ii6Var.a, ii6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                        jSONObject = new JSONObject();
                    }
                    long l2 = qmgVar2.l();
                    try {
                        jSONObject.put("requestId", l2);
                        jSONObject.put(TeXSymbolParser.TYPE_ATTR, "LOAD");
                    } catch (JSONException unused2) {
                    }
                    qmgVar2.n(l2, jSONObject.toString());
                    qmgVar2.j.a(l2, o2);
                    break;
                } else {
                    qf6.j("MediaInfo and MediaQueueData should not be both null");
                    break;
                }
            default:
                qmg qmgVar3 = ie9Var.c;
                xmg o3 = o();
                qmgVar3.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l3 = qmgVar3.l();
                long j2 = ((g07) obj).a;
                try {
                    jSONObject4.put("requestId", l3);
                    jSONObject4.put(TeXSymbolParser.TYPE_ATTR, "SEEK");
                    jSONObject4.put("mediaSessionId", qmgVar3.p());
                    Pattern pattern2 = se1.a;
                    jSONObject4.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                qmgVar3.n(l3, jSONObject4.toString());
                qmgVar3.g = Long.valueOf(j2);
                qmgVar3.m.a(l3, new k49(qmgVar3, o3, z ? 1 : 0, (byte) 27));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gng(ie9 ie9Var, Object obj, byte b) {
        super(ie9Var, false);
        this.r = b;
        this.s = ie9Var;
        this.t = obj;
    }
}
