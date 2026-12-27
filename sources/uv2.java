// default package

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class uv2 {
    public final /* synthetic */ byte a = 0;
    public r06 b;
    public nch c;
    public r14 d;
    public boolean e;
    public boolean f;

    public uv2(List list, nch nchVar, r14 r14Var, boolean z, boolean z2) {
        boolean z3 = true;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            ((l14) it.next()).getClass();
        } else {
            z3 = false;
        }
        v2h.e("Composition must have at least one non-looping sequence.", z3);
        this.b = r06.q(list);
        this.c = nchVar;
        this.d = r14Var;
        this.e = z;
        this.f = z2;
    }

    public final uv2 a() {
        return new uv2(this.b, this.c, this.d, this.e, this.f);
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                r06 r06Var = this.b;
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (int i = 0; i < r06Var.size(); i++) {
                        jSONArray.put(((l14) r06Var.get(i)).b());
                    }
                    jSONObject.put("sequences", jSONArray);
                    jSONObject.put("effects", this.d.a());
                    jSONObject.put("transmuxAudio", false);
                    jSONObject.put("transmuxVideo", this.e);
                    jSONObject.put("hdrMode", 0);
                    jSONObject.put("retainHdrFromUltraHdrImage", this.f);
                } catch (JSONException e) {
                    flf.h("Composition", "JSON conversion failed.", e);
                    jSONObject = new JSONObject();
                }
                return jSONObject.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ uv2() {
    }
}
