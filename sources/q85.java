// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class q85 {
    public final long a;
    public final List b;
    public final long c;

    public q85(JSONObject jSONObject) {
        long optLong = jSONObject.optLong("valid_until", 0L);
        this.a = optLong;
        JSONArray jSONArray = jSONObject.getJSONArray("messages");
        if (jSONArray.length() == 0 || jSONArray.length() > 255 || optLong < 0) {
            throw new JSONException("Invalid transaction");
        }
        ArrayList arrayList = new ArrayList();
        long j = 0;
        int i = 0;
        while (i < jSONArray.length()) {
            p85 p85Var = new p85(jSONArray.getJSONObject(i));
            long j2 = p85Var.e;
            long j3 = j + j2;
            if (!((j2 ^ j) < 0) && !((j ^ j3) >= 0)) {
                throw new ArithmeticException();
            }
            arrayList.add(p85Var);
            i++;
            j = j3;
        }
        this.c = j;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }

    public final String[] a() {
        List list = this.b;
        String[] strArr = new String[list.size() * 5];
        for (int i = 0; i < list.size(); i++) {
            p85 p85Var = (p85) list.get(i);
            int i2 = i * 5;
            strArr[i2] = p85Var.a;
            strArr[i2 + 1] = Long.toString(p85Var.e);
            strArr[i2 + 2] = p85Var.b;
            strArr[i2 + 3] = p85Var.c;
            strArr[i2 + 4] = p85Var.f ? "1" : "0";
        }
        return strArr;
    }
}
