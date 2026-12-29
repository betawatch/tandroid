// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class tjh {
    public static void a(ArrayList arrayList) {
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            cs2 cs2Var = (cs2) obj;
            s73 s73Var = new s73(cs2Var);
            for (sa9 sa9Var : cs2Var.b) {
                boolean z = cs2Var.e;
                t73 t73Var = new t73(sa9Var, z);
                if (!hashMap.containsKey(t73Var)) {
                    hashMap.put(t73Var, new HashSet());
                }
                Set set = (Set) hashMap.get(t73Var);
                if (!set.isEmpty() && !z) {
                    throw new IllegalArgumentException("Multiple components provide " + sa9Var + ".");
                }
                set.add(s73Var);
            }
        }
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            for (s73 s73Var2 : (Set) it.next()) {
                for (ci3 ci3Var : s73Var2.a.c) {
                    if (ci3Var.c == 0) {
                        Set<s73> set2 = (Set) hashMap.get(new t73(ci3Var.a, ci3Var.b == 2));
                        if (set2 != null) {
                            for (s73 s73Var3 : set2) {
                                s73Var2.b.add(s73Var3);
                                s73Var3.c.add(s73Var2);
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
            s73 s73Var4 = (s73) it3.next();
            if (s73Var4.c.isEmpty()) {
                hashSet2.add(s73Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            s73 s73Var5 = (s73) hashSet2.iterator().next();
            hashSet2.remove(s73Var5);
            i++;
            Iterator it4 = s73Var5.b.iterator();
            while (it4.hasNext()) {
                s73 s73Var6 = (s73) it4.next();
                s73Var6.c.remove(s73Var5);
                if (s73Var6.c.isEmpty()) {
                    hashSet2.add(s73Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = hashSet.iterator();
        while (it5.hasNext()) {
            s73 s73Var7 = (s73) it5.next();
            if (!s73Var7.c.isEmpty() && !s73Var7.b.isEmpty()) {
                arrayList2.add(s73Var7.a);
            }
        }
        throw new di3("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
