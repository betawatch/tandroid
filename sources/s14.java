// default package

import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class s14 {
    public static final s14 c;
    public final t06 a;
    public final t06 b;

    static {
        vv4 vv4Var = t06.b;
        tq9 tq9Var = tq9.e;
        c = new s14(tq9Var, tq9Var);
    }

    public s14(List list, List list2) {
        this.a = t06.q(list);
        this.b = t06.q(list2);
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        t06 t06Var = this.a;
        boolean isEmpty = t06Var.isEmpty();
        t06 t06Var2 = this.b;
        if (isEmpty && t06Var2.isEmpty()) {
            return jSONObject;
        }
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < t06Var.size(); i++) {
            jSONArray.put(((f50) t06Var.get(i)).getClass().getSimpleName());
        }
        try {
            jSONObject.put(MediaStreamTrack.AUDIO_TRACK_KIND, jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            for (int i2 = 0; i2 < t06Var2.size(); i2++) {
                jSONArray2.put(((r14) t06Var2.get(i2)).getClass().getSimpleName());
            }
            jSONObject.put(MediaStreamTrack.VIDEO_TRACK_KIND, jSONArray2);
            return jSONObject;
        } catch (JSONException e) {
            rmf.h("Effects", "JSON conversion failed.", e);
            return new JSONObject();
        }
    }

    public final String toString() {
        return a().toString();
    }
}
