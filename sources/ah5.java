// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ah5 {
    public final long a;
    public final List b;
    public final long c;

    public ah5(JSONObject jSONObject) {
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
            zg5 zg5Var = new zg5(jSONArray.getJSONObject(i));
            long j2 = zg5Var.e;
            long j3 = j + j2;
            if (!((j2 ^ j) < 0) && !((j ^ j3) >= 0)) {
                throw new ArithmeticException();
            }
            arrayList.add(zg5Var);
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
            zg5 zg5Var = (zg5) list.get(i);
            int i2 = i * 5;
            strArr[i2] = zg5Var.a;
            strArr[i2 + 1] = Long.toString(zg5Var.e);
            strArr[i2 + 2] = zg5Var.b;
            strArr[i2 + 3] = zg5Var.c;
            strArr[i2 + 4] = zg5Var.f ? "1" : "0";
        }
        return strArr;
    }
}
