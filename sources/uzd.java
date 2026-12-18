// default package

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class uzd extends q3e {
    public final /* synthetic */ byte r;
    public final /* synthetic */ tp9 s;
    public final /* synthetic */ Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uzd(tp9 tp9Var, int[] iArr) {
        super(tp9Var, true);
        this.r = (byte) 0;
        this.s = tp9Var;
        this.t = iArr;
    }

    @Override // q3e
    public final void n() {
        JSONObject jSONObject;
        byte b = this.r;
        Object obj = this.t;
        tp9 tp9Var = this.s;
        boolean z = false;
        switch (b) {
            case 0:
                ezd ezdVar = tp9Var.c;
                lzd o = o();
                int[] iArr = (int[]) obj;
                ezdVar.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l = ezdVar.l();
                try {
                    jSONObject2.put("requestId", l);
                    jSONObject2.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_GET_ITEMS");
                    jSONObject2.put("mediaSessionId", ezdVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject2.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                ezdVar.n(l, jSONObject2.toString());
                ezdVar.s.a(l, o);
                break;
            case 1:
                ezd ezdVar2 = tp9Var.c;
                lzd o2 = o();
                l57 l57Var = (l57) obj;
                ezdVar2.getClass();
                MediaInfo mediaInfo = l57Var.a;
                c67 c67Var = l57Var.b;
                if (mediaInfo != null || c67Var != null) {
                    long[] jArr = l57Var.f;
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        MediaInfo mediaInfo2 = l57Var.a;
                        if (mediaInfo2 != null) {
                            jSONObject3.put("media", mediaInfo2.b());
                        }
                        if (c67Var != null) {
                            jSONObject3.put("queueData", c67Var.b());
                        }
                        jSONObject3.putOpt("autoplay", l57Var.c);
                        long j = l57Var.d;
                        if (j != -1) {
                            Pattern pattern = vf1.a;
                            jSONObject3.put("currentTime", j / 1000.0d);
                        }
                        jSONObject3.put("playbackRate", l57Var.e);
                        jSONObject3.putOpt("credentials", l57Var.r);
                        jSONObject3.putOpt("credentialsType", l57Var.s);
                        jSONObject3.putOpt("atvCredentials", l57Var.w);
                        jSONObject3.putOpt("atvCredentialsType", l57Var.x);
                        if (jArr != null) {
                            JSONArray jSONArray2 = new JSONArray();
                            for (int i2 = 0; i2 < jArr.length; i2++) {
                                jSONArray2.put(i2, jArr[i2]);
                            }
                            jSONObject3.put("activeTrackIds", jSONArray2);
                        }
                        jSONObject3.putOpt("customData", l57Var.n);
                        jSONObject3.put("requestId", l57Var.y);
                        jSONObject = jSONObject3;
                    } catch (JSONException e) {
                        jq6 jq6Var = l57.H;
                        Log.e(jq6Var.a, jq6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                        jSONObject = new JSONObject();
                    }
                    long l2 = ezdVar2.l();
                    try {
                        jSONObject.put("requestId", l2);
                        jSONObject.put(TeXSymbolParser.TYPE_ATTR, "LOAD");
                    } catch (JSONException unused2) {
                    }
                    ezdVar2.n(l2, jSONObject.toString());
                    ezdVar2.j.a(l2, o2);
                    break;
                } else {
                    nn6.k("MediaInfo and MediaQueueData should not be both null");
                    break;
                }
            default:
                ezd ezdVar3 = tp9Var.c;
                lzd o3 = o();
                ezdVar3.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l3 = ezdVar3.l();
                long j2 = ((q87) obj).a;
                try {
                    jSONObject4.put("requestId", l3);
                    jSONObject4.put(TeXSymbolParser.TYPE_ATTR, "SEEK");
                    jSONObject4.put("mediaSessionId", ezdVar3.p());
                    Pattern pattern2 = vf1.a;
                    jSONObject4.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                ezdVar3.n(l3, jSONObject4.toString());
                ezdVar3.g = Long.valueOf(j2);
                ezdVar3.m.a(l3, new iga(ezdVar3, o3, z ? 1 : 0, (byte) 18));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uzd(tp9 tp9Var, Object obj, byte b) {
        super(tp9Var, false);
        this.r = b;
        this.s = tp9Var;
        this.t = obj;
    }
}
