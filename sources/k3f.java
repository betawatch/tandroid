// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class k3f {
    public static void a(ArrayList arrayList) {
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            vt2 vt2Var = (vt2) obj;
            s93 s93Var = new s93(vt2Var);
            for (kg9 kg9Var : vt2Var.b) {
                boolean z = vt2Var.e;
                t93 t93Var = new t93(kg9Var, z);
                if (!hashMap.containsKey(t93Var)) {
                    hashMap.put(t93Var, new HashSet());
                }
                Set set = (Set) hashMap.get(t93Var);
                if (!set.isEmpty() && !z) {
                    throw new IllegalArgumentException("Multiple components provide " + kg9Var + ".");
                }
                set.add(s93Var);
            }
        }
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            for (s93 s93Var2 : (Set) it.next()) {
                for (ak3 ak3Var : s93Var2.a.c) {
                    if (ak3Var.c == 0) {
                        Set<s93> set2 = (Set) hashMap.get(new t93(ak3Var.a, ak3Var.b == 2));
                        if (set2 != null) {
                            for (s93 s93Var3 : set2) {
                                s93Var2.b.add(s93Var3);
                                s93Var3.c.add(s93Var2);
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
            s93 s93Var4 = (s93) it3.next();
            if (s93Var4.c.isEmpty()) {
                hashSet2.add(s93Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            s93 s93Var5 = (s93) hashSet2.iterator().next();
            hashSet2.remove(s93Var5);
            i++;
            Iterator it4 = s93Var5.b.iterator();
            while (it4.hasNext()) {
                s93 s93Var6 = (s93) it4.next();
                s93Var6.c.remove(s93Var5);
                if (s93Var6.c.isEmpty()) {
                    hashSet2.add(s93Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = hashSet.iterator();
        while (it5.hasNext()) {
            s93 s93Var7 = (s93) it5.next();
            if (!s93Var7.c.isEmpty() && !s93Var7.b.isEmpty()) {
                arrayList2.add(s93Var7.a);
            }
        }
        throw new bk3("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
