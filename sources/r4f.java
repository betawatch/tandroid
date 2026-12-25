// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class r4f {
    public static void a(ArrayList arrayList) {
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            wu2 wu2Var = (wu2) obj;
            ua3 ua3Var = new ua3(wu2Var);
            for (eh9 eh9Var : wu2Var.b) {
                boolean z = wu2Var.e;
                va3 va3Var = new va3(eh9Var, z);
                if (!hashMap.containsKey(va3Var)) {
                    hashMap.put(va3Var, new HashSet());
                }
                Set set = (Set) hashMap.get(va3Var);
                if (!set.isEmpty() && !z) {
                    throw new IllegalArgumentException("Multiple components provide " + eh9Var + ".");
                }
                set.add(ua3Var);
            }
        }
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            for (ua3 ua3Var2 : (Set) it.next()) {
                for (dl3 dl3Var : ua3Var2.a.c) {
                    if (dl3Var.c == 0) {
                        Set<ua3> set2 = (Set) hashMap.get(new va3(dl3Var.a, dl3Var.b == 2));
                        if (set2 != null) {
                            for (ua3 ua3Var3 : set2) {
                                ua3Var2.b.add(ua3Var3);
                                ua3Var3.c.add(ua3Var2);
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
            ua3 ua3Var4 = (ua3) it3.next();
            if (ua3Var4.c.isEmpty()) {
                hashSet2.add(ua3Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            ua3 ua3Var5 = (ua3) hashSet2.iterator().next();
            hashSet2.remove(ua3Var5);
            i++;
            Iterator it4 = ua3Var5.b.iterator();
            while (it4.hasNext()) {
                ua3 ua3Var6 = (ua3) it4.next();
                ua3Var6.c.remove(ua3Var5);
                if (ua3Var6.c.isEmpty()) {
                    hashSet2.add(ua3Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = hashSet.iterator();
        while (it5.hasNext()) {
            ua3 ua3Var7 = (ua3) it5.next();
            if (!ua3Var7.c.isEmpty() && !ua3Var7.b.isEmpty()) {
                arrayList2.add(ua3Var7.a);
            }
        }
        throw new el3("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
