// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class jpe {
    public static void a(ArrayList arrayList) {
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            es2 es2Var = (es2) obj;
            y73 y73Var = new y73(es2Var);
            for (i89 i89Var : es2Var.b) {
                boolean z = es2Var.e;
                z73 z73Var = new z73(i89Var, z);
                if (!hashMap.containsKey(z73Var)) {
                    hashMap.put(z73Var, new HashSet());
                }
                Set set = (Set) hashMap.get(z73Var);
                if (!set.isEmpty() && !z) {
                    throw new IllegalArgumentException("Multiple components provide " + i89Var + ".");
                }
                set.add(y73Var);
            }
        }
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            for (y73 y73Var2 : (Set) it.next()) {
                for (zg3 zg3Var : y73Var2.a.c) {
                    if (zg3Var.c == 0) {
                        Set<y73> set2 = (Set) hashMap.get(new z73(zg3Var.a, zg3Var.b == 2));
                        if (set2 != null) {
                            for (y73 y73Var3 : set2) {
                                y73Var2.b.add(y73Var3);
                                y73Var3.c.add(y73Var2);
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
            y73 y73Var4 = (y73) it3.next();
            if (y73Var4.c.isEmpty()) {
                hashSet2.add(y73Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            y73 y73Var5 = (y73) hashSet2.iterator().next();
            hashSet2.remove(y73Var5);
            i++;
            Iterator it4 = y73Var5.b.iterator();
            while (it4.hasNext()) {
                y73 y73Var6 = (y73) it4.next();
                y73Var6.c.remove(y73Var5);
                if (y73Var6.c.isEmpty()) {
                    hashSet2.add(y73Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = hashSet.iterator();
        while (it5.hasNext()) {
            y73 y73Var7 = (y73) it5.next();
            if (!y73Var7.c.isEmpty() && !y73Var7.b.isEmpty()) {
                arrayList2.add(y73Var7.a);
            }
        }
        throw new ah3("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
