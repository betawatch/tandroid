// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class bb5 {
    public final long a;
    public final List b;
    public final long c;

    public bb5(JSONObject jSONObject) {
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
            ab5 ab5Var = new ab5(jSONArray.getJSONObject(i));
            long j2 = ab5Var.e;
            long j3 = j + j2;
            if (!((j2 ^ j) < 0) && !((j ^ j3) >= 0)) {
                throw new ArithmeticException();
            }
            arrayList.add(ab5Var);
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
            ab5 ab5Var = (ab5) list.get(i);
            int i2 = i * 5;
            strArr[i2] = ab5Var.a;
            strArr[i2 + 1] = Long.toString(ab5Var.e);
            strArr[i2 + 2] = ab5Var.b;
            strArr[i2 + 3] = ab5Var.c;
            strArr[i2 + 4] = ab5Var.f ? "1" : "0";
        }
        return strArr;
    }
}
