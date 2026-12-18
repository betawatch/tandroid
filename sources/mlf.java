// default package

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class mlf {
    public static HashMap a(ef1 ef1Var) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("number", nlf.e((String) ef1Var.a));
        hashMap2.put("cvc", nlf.e((String) ef1Var.b));
        hashMap2.put("exp_month", (Integer) ef1Var.m);
        hashMap2.put("exp_year", (Integer) ef1Var.n);
        hashMap2.put("name", nlf.e((String) ef1Var.c));
        hashMap2.put("currency", nlf.e((String) ef1Var.l));
        hashMap2.put("address_line1", nlf.e((String) ef1Var.d));
        hashMap2.put("address_line2", nlf.e((String) ef1Var.e));
        hashMap2.put("address_city", nlf.e((String) ef1Var.f));
        hashMap2.put("address_zip", nlf.e((String) ef1Var.h));
        hashMap2.put("address_state", nlf.e((String) ef1Var.g));
        hashMap2.put("address_country", nlf.e((String) ef1Var.i));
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
