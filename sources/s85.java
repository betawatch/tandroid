// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class s85 {
    public final long a;
    public final List b;
    public final long c;

    public s85(JSONObject jSONObject) {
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
            r85 r85Var = new r85(jSONArray.getJSONObject(i));
            long j2 = r85Var.e;
            long j3 = j + j2;
            if (!((j2 ^ j) < 0) && !((j ^ j3) >= 0)) {
                throw new ArithmeticException();
            }
            arrayList.add(r85Var);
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
            r85 r85Var = (r85) list.get(i);
            int i2 = i * 5;
            strArr[i2] = r85Var.a;
            strArr[i2 + 1] = Long.toString(r85Var.e);
            strArr[i2 + 2] = r85Var.b;
            strArr[i2 + 3] = r85Var.c;
            strArr[i2 + 4] = r85Var.f ? "1" : "0";
        }
        return strArr;
    }
}
