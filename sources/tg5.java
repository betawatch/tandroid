// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class tg5 {
    public final long a;
    public final List b;
    public final long c;

    public tg5(JSONObject jSONObject) {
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
            sg5 sg5Var = new sg5(jSONArray.getJSONObject(i));
            long j2 = sg5Var.e;
            long j3 = j + j2;
            if (!((j2 ^ j) < 0) && !((j ^ j3) >= 0)) {
                throw new ArithmeticException();
            }
            arrayList.add(sg5Var);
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
            sg5 sg5Var = (sg5) list.get(i);
            int i2 = i * 5;
            strArr[i2] = sg5Var.a;
            strArr[i2 + 1] = Long.toString(sg5Var.e);
            strArr[i2 + 2] = sg5Var.b;
            strArr[i2 + 3] = sg5Var.c;
            strArr[i2 + 4] = sg5Var.f ? "1" : "0";
        }
        return strArr;
    }
}
