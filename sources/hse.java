// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class hse {
    public static void a(ArrayList arrayList) {
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            qs2 qs2Var = (qs2) obj;
            m83 m83Var = new m83(qs2Var);
            for (p99 p99Var : qs2Var.b) {
                boolean z = qs2Var.e;
                n83 n83Var = new n83(p99Var, z);
                if (!hashMap.containsKey(n83Var)) {
                    hashMap.put(n83Var, new HashSet());
                }
                Set set = (Set) hashMap.get(n83Var);
                if (!set.isEmpty() && !z) {
                    throw new IllegalArgumentException("Multiple components provide " + p99Var + ".");
                }
                set.add(m83Var);
            }
        }
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            for (m83 m83Var2 : (Set) it.next()) {
                for (lh3 lh3Var : m83Var2.a.c) {
                    if (lh3Var.c == 0) {
                        Set<m83> set2 = (Set) hashMap.get(new n83(lh3Var.a, lh3Var.b == 2));
                        if (set2 != null) {
                            for (m83 m83Var3 : set2) {
                                m83Var2.b.add(m83Var3);
                                m83Var3.c.add(m83Var2);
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
            m83 m83Var4 = (m83) it3.next();
            if (m83Var4.c.isEmpty()) {
                hashSet2.add(m83Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            m83 m83Var5 = (m83) hashSet2.iterator().next();
            hashSet2.remove(m83Var5);
            i++;
            Iterator it4 = m83Var5.b.iterator();
            while (it4.hasNext()) {
                m83 m83Var6 = (m83) it4.next();
                m83Var6.c.remove(m83Var5);
                if (m83Var6.c.isEmpty()) {
                    hashSet2.add(m83Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = hashSet.iterator();
        while (it5.hasNext()) {
            m83 m83Var7 = (m83) it5.next();
            if (!m83Var7.c.isEmpty() && !m83Var7.b.isEmpty()) {
                arrayList2.add(m83Var7.a);
            }
        }
        throw new mh3("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
