// default package

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class f5f {
    public static HashMap a(nd1 nd1Var) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("number", i5f.e((String) nd1Var.a));
        hashMap2.put("cvc", i5f.e((String) nd1Var.b));
        hashMap2.put("exp_month", (Integer) nd1Var.m);
        hashMap2.put("exp_year", (Integer) nd1Var.n);
        hashMap2.put("name", i5f.e((String) nd1Var.c));
        hashMap2.put("currency", i5f.e((String) nd1Var.l));
        hashMap2.put("address_line1", i5f.e((String) nd1Var.d));
        hashMap2.put("address_line2", i5f.e((String) nd1Var.e));
        hashMap2.put("address_city", i5f.e((String) nd1Var.f));
        hashMap2.put("address_zip", i5f.e((String) nd1Var.h));
        hashMap2.put("address_state", i5f.e((String) nd1Var.g));
        hashMap2.put("address_country", i5f.e((String) nd1Var.i));
        Iterator it = new HashSet(hashMap2.keySet()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (hashMap2.get(str) == null) {
                hashMap2.remove(str);
            }
        }
        hashMap.put("card", hashMap2);
        return hashMap;
    }
}
