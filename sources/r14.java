// default package

import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class r14 {
    public static final r14 c;
    public final r06 a;
    public final r06 b;

    static {
        uv4 uv4Var = r06.b;
        up9 up9Var = up9.e;
        c = new r14(up9Var, up9Var);
    }

    public r14(List list, List list2) {
        this.a = r06.q(list);
        this.b = r06.q(list2);
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        r06 r06Var = this.a;
        boolean isEmpty = r06Var.isEmpty();
        r06 r06Var2 = this.b;
        if (isEmpty && r06Var2.isEmpty()) {
            return jSONObject;
        }
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < r06Var.size(); i++) {
            jSONArray.put(((f50) r06Var.get(i)).getClass().getSimpleName());
        }
        try {
            jSONObject.put(MediaStreamTrack.AUDIO_TRACK_KIND, jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            for (int i2 = 0; i2 < r06Var2.size(); i2++) {
                jSONArray2.put(((q14) r06Var2.get(i2)).getClass().getSimpleName());
            }
            jSONObject.put(MediaStreamTrack.VIDEO_TRACK_KIND, jSONArray2);
            return jSONObject;
        } catch (JSONException e) {
            flf.h("Effects", "JSON conversion failed.", e);
            return new JSONObject();
        }
    }

    public final String toString() {
        return a().toString();
    }
}
