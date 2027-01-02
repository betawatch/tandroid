// default package

import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pv3 {
    public static final pv3 c;
    public final xp5 a;
    public final xp5 b;

    static {
        sn4 sn4Var = xp5.b;
        da9 da9Var = da9.e;
        c = new pv3(da9Var, da9Var);
    }

    public pv3(List list, List list2) {
        this.a = xp5.q(list);
        this.b = xp5.q(list2);
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        xp5 xp5Var = this.a;
        boolean isEmpty = xp5Var.isEmpty();
        xp5 xp5Var2 = this.b;
        if (isEmpty && xp5Var2.isEmpty()) {
            return jSONObject;
        }
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < xp5Var.size(); i++) {
            jSONArray.put(((k40) xp5Var.get(i)).getClass().getSimpleName());
        }
        try {
            jSONObject.put(MediaStreamTrack.AUDIO_TRACK_KIND, jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            for (int i2 = 0; i2 < xp5Var2.size(); i2++) {
                jSONArray2.put(((ov3) xp5Var2.get(i2)).getClass().getSimpleName());
            }
            jSONObject.put(MediaStreamTrack.VIDEO_TRACK_KIND, jSONArray2);
            return jSONObject;
        } catch (JSONException e) {
            dog.h("Effects", "JSON conversion failed.", e);
            return new JSONObject();
        }
    }

    public final String toString() {
        return a().toString();
    }
}
