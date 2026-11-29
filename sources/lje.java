// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class lje {
    public static void a(ArrayList arrayList) {
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            lr2 lr2Var = (lr2) obj;
            y63 y63Var = new y63(lr2Var);
            for (z29 z29Var : lr2Var.b) {
                boolean z = lr2Var.e;
                z63 z63Var = new z63(z29Var, z);
                if (!hashMap.containsKey(z63Var)) {
                    hashMap.put(z63Var, new HashSet());
                }
                Set set = (Set) hashMap.get(z63Var);
                if (!set.isEmpty() && !z) {
                    throw new IllegalArgumentException("Multiple components provide " + z29Var + ".");
                }
                set.add(y63Var);
            }
        }
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            for (y63 y63Var2 : (Set) it.next()) {
                for (zf3 zf3Var : y63Var2.a.c) {
                    if (zf3Var.c == 0) {
                        Set<y63> set2 = (Set) hashMap.get(new z63(zf3Var.a, zf3Var.b == 2));
                        if (set2 != null) {
                            for (y63 y63Var3 : set2) {
                                y63Var2.b.add(y63Var3);
                                y63Var3.c.add(y63Var2);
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
            y63 y63Var4 = (y63) it3.next();
            if (y63Var4.c.isEmpty()) {
                hashSet2.add(y63Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            y63 y63Var5 = (y63) hashSet2.iterator().next();
            hashSet2.remove(y63Var5);
            i++;
            Iterator it4 = y63Var5.b.iterator();
            while (it4.hasNext()) {
                y63 y63Var6 = (y63) it4.next();
                y63Var6.c.remove(y63Var5);
                if (y63Var6.c.isEmpty()) {
                    hashSet2.add(y63Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = hashSet.iterator();
        while (it5.hasNext()) {
            y63 y63Var7 = (y63) it5.next();
            if (!y63Var7.c.isEmpty() && !y63Var7.b.isEmpty()) {
                arrayList2.add(y63Var7.a);
            }
        }
        throw new ag3("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
