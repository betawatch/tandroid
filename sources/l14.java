// default package

import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class l14 {
    public static final d16 e = d16.p(2, 1, 2);
    public final up9 a;
    public final d16 b;
    public final boolean c;
    public final boolean d;

    public l14(rl2 rl2Var) {
        up9 g = ((p06) rl2Var.b).g();
        this.a = g;
        boolean z = true;
        v2h.e("The sequence must contain at least one EditedMediaItem.", !g.isEmpty());
        d16 d16Var = (d16) rl2Var.c;
        if (d16Var.contains(-2)) {
            if (k14.d(((k14) g.get(0)).a) && !d16Var.contains(1) && !d16Var.contains(2)) {
                z = false;
            }
            v2h.e("If the first item in the sequence is a Gap, then forceAudioTrack or forceVideoTrack flag must be set", z);
        }
        this.b = d16Var;
        this.c = d16Var.contains(1);
        this.d = d16Var.contains(2);
    }

    public final boolean a() {
        int i = 0;
        while (true) {
            up9 up9Var = this.a;
            if (i >= up9Var.d) {
                return false;
            }
            if (k14.d(((k14) up9Var.get(i)).a)) {
                return true;
            }
            i++;
        }
    }

    public final JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            int i = 0;
            while (true) {
                up9 up9Var = this.a;
                if (i >= up9Var.d) {
                    jSONObject.put("mediaItems", jSONArray);
                    jSONObject.put("trackTypes", new JSONArray((Collection) this.b));
                    jSONObject.put("isLooping", false);
                    return jSONObject;
                }
                jSONArray.put(((k14) up9Var.get(i)).f());
                i++;
            }
        } catch (JSONException e2) {
            flf.h("EditedSequence", "JSON conversion failed.", e2);
            return new JSONObject();
        }
    }

    public final String toString() {
        return b().toString();
    }
}
