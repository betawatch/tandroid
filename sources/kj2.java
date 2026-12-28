// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class kj2 {
    public final ArrayList a;

    public kj2(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(new gx8(optJSONObject));
                }
            }
        }
        this.a = arrayList;
    }

    public final synchronized List a() {
        return DesugarCollections.unmodifiableList(new ArrayList(this.a));
    }

    public final jj2 b(int i) {
        return (jj2) this.a.get(i);
    }

    public kj2(byte b) {
        switch (b) {
            case 3:
                this.a = new ArrayList();
                break;
            default:
                this.a = new ArrayList();
                break;
        }
    }

    public kj2(ArrayList arrayList) {
        this.a = arrayList;
    }

    public kj2(jj2 jj2Var) {
        ArrayList arrayList = new ArrayList(1);
        this.a = arrayList;
        arrayList.add(jj2Var);
    }
}
