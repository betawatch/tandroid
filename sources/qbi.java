// default package

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class qbi {
    public static HashMap a(vd1 vd1Var) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("number", sbi.e((String) vd1Var.a));
        hashMap2.put("cvc", sbi.e((String) vd1Var.b));
        hashMap2.put("exp_month", (Integer) vd1Var.m);
        hashMap2.put("exp_year", (Integer) vd1Var.n);
        hashMap2.put("name", sbi.e((String) vd1Var.c));
        hashMap2.put("currency", sbi.e((String) vd1Var.l));
        hashMap2.put("address_line1", sbi.e((String) vd1Var.d));
        hashMap2.put("address_line2", sbi.e((String) vd1Var.e));
        hashMap2.put("address_city", sbi.e((String) vd1Var.f));
        hashMap2.put("address_zip", sbi.e((String) vd1Var.h));
        hashMap2.put("address_state", sbi.e((String) vd1Var.g));
        hashMap2.put("address_country", sbi.e((String) vd1Var.i));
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
