// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class sng {
    public static void a(ArrayList arrayList) {
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            pu2 pu2Var = (pu2) obj;
            ma3 ma3Var = new ma3(pu2Var);
            for (zg9 zg9Var : pu2Var.b) {
                boolean z = pu2Var.e;
                na3 na3Var = new na3(zg9Var, z);
                if (!hashMap.containsKey(na3Var)) {
                    hashMap.put(na3Var, new HashSet());
                }
                Set set = (Set) hashMap.get(na3Var);
                if (!set.isEmpty() && !z) {
                    throw new IllegalArgumentException("Multiple components provide " + zg9Var + ".");
                }
                set.add(ma3Var);
            }
        }
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            for (ma3 ma3Var2 : (Set) it.next()) {
                for (wk3 wk3Var : ma3Var2.a.c) {
                    if (wk3Var.c == 0) {
                        Set<ma3> set2 = (Set) hashMap.get(new na3(wk3Var.a, wk3Var.b == 2));
                        if (set2 != null) {
                            for (ma3 ma3Var3 : set2) {
                                ma3Var2.b.add(ma3Var3);
                                ma3Var3.c.add(ma3Var2);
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
            ma3 ma3Var4 = (ma3) it3.next();
            if (ma3Var4.c.isEmpty()) {
                hashSet2.add(ma3Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            ma3 ma3Var5 = (ma3) hashSet2.iterator().next();
            hashSet2.remove(ma3Var5);
            i++;
            Iterator it4 = ma3Var5.b.iterator();
            while (it4.hasNext()) {
                ma3 ma3Var6 = (ma3) it4.next();
                ma3Var6.c.remove(ma3Var5);
                if (ma3Var6.c.isEmpty()) {
                    hashSet2.add(ma3Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = hashSet.iterator();
        while (it5.hasNext()) {
            ma3 ma3Var7 = (ma3) it5.next();
            if (!ma3Var7.c.isEmpty() && !ma3Var7.b.isEmpty()) {
                arrayList2.add(ma3Var7.a);
            }
        }
        throw new xk3("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
