// default package

import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jv3 {
    public static final jq5 e = jq5.p(2, 1, 2);
    public final da9 a;
    public final jq5 b;
    public final boolean c;
    public final boolean d;

    public jv3(cu3 cu3Var) {
        da9 g = ((vp5) cu3Var.b).g();
        this.a = g;
        boolean z = true;
        d7i.e("The sequence must contain at least one EditedMediaItem.", !g.isEmpty());
        jq5 jq5Var = (jq5) cu3Var.c;
        if (jq5Var.contains(-2)) {
            if (iv3.d(((iv3) g.get(0)).a) && !jq5Var.contains(1) && !jq5Var.contains(2)) {
                z = false;
            }
            d7i.e("If the first item in the sequence is a Gap, then forceAudioTrack or forceVideoTrack flag must be set", z);
        }
        this.b = jq5Var;
        this.c = jq5Var.contains(1);
        this.d = jq5Var.contains(2);
    }

    public final boolean a() {
        int i = 0;
        while (true) {
            da9 da9Var = this.a;
            if (i >= da9Var.d) {
                return false;
            }
            if (iv3.d(((iv3) da9Var.get(i)).a)) {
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
                da9 da9Var = this.a;
                if (i >= da9Var.d) {
                    jSONObject.put("mediaItems", jSONArray);
                    jSONObject.put("trackTypes", new JSONArray((Collection) this.b));
                    jSONObject.put("isLooping", false);
                    return jSONObject;
                }
                jSONArray.put(((iv3) da9Var.get(i)).f());
                i++;
            }
        } catch (JSONException e2) {
            dog.h("EditedSequence", "JSON conversion failed.", e2);
            return new JSONObject();
        }
    }

    public final String toString() {
        return b().toString();
    }
}
