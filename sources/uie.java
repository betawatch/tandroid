// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class uie {
    public static void a(ArrayList arrayList) {
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            oq2 oq2Var = (oq2) obj;
            a63 a63Var = new a63(oq2Var);
            for (q29 q29Var : oq2Var.b) {
                boolean z = oq2Var.e;
                b63 b63Var = new b63(q29Var, z);
                if (!hashMap.containsKey(b63Var)) {
                    hashMap.put(b63Var, new HashSet());
                }
                Set set = (Set) hashMap.get(b63Var);
                if (!set.isEmpty() && !z) {
                    throw new IllegalArgumentException("Multiple components provide " + q29Var + ".");
                }
                set.add(a63Var);
            }
        }
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            for (a63 a63Var2 : (Set) it.next()) {
                for (ze3 ze3Var : a63Var2.a.c) {
                    if (ze3Var.c == 0) {
                        Set<a63> set2 = (Set) hashMap.get(new b63(ze3Var.a, ze3Var.b == 2));
                        if (set2 != null) {
                            for (a63 a63Var3 : set2) {
                                a63Var2.b.add(a63Var3);
                                a63Var3.c.add(a63Var2);
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = new HashSet();
        Iterator it2 = hashMap.values().iterator();
        while (it2.hasNext()) {
            hashSet.addAll((Set) it2.next());
        }
        HashSet hashSet2 = new HashSet();
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            a63 a63Var4 = (a63) it3.next();
            if (a63Var4.c.isEmpty()) {
                hashSet2.add(a63Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            a63 a63Var5 = (a63) hashSet2.iterator().next();
            hashSet2.remove(a63Var5);
            i++;
            Iterator it4 = a63Var5.b.iterator();
            while (it4.hasNext()) {
                a63 a63Var6 = (a63) it4.next();
                a63Var6.c.remove(a63Var5);
                if (a63Var6.c.isEmpty()) {
                    hashSet2.add(a63Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = hashSet.iterator();
        while (it5.hasNext()) {
            a63 a63Var7 = (a63) it5.next();
            if (!a63Var7.c.isEmpty() && !a63Var7.b.isEmpty()) {
                arrayList2.add(a63Var7.a);
            }
        }
        throw new af3("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
